package com.endava.littlehappiness.service.impl;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.OrderProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.service.MailSenderService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * It implements all the methods to sent mail It implements the
 * MailSenderService interface
 */
@RequiredArgsConstructor
@Service
public class MailSenderServiceImpl implements MailSenderService {

	private final JavaMailSender javaMailSender;
	private final UserHelperServiceImpl userHelperService;

	@Value("${spring.mail.username}")
	private String fromEmail;

	@Value("${email.logo.path}")
	private String emailLogoPath;

	/**
	 * Sends mail for each successful order placed and contains all the order
	 * related information in it.
	 * 
	 * @param order order data object which is placed recently by the customer
	 * @return ApiResponse<String> ApiResponse of String containing message if the
	 *         email is successfully sent or not
	 */
	@Override
	public ApiResponse<String> sendEmailWithHtmlBodyForOrderConfirmation(OrdersDTO order) {
		try {
			if (Optional.ofNullable(order).isEmpty())
				return ApiResponse.failure(ConstantLiterals.EMAIL_SENDING_FAIL.getValue());

			Users user = userHelperService.getUser();
			if (Optional.ofNullable(user).isEmpty())
				return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

			MimeMessage message = javaMailSender.createMimeMessage();
			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			String recipient = user.getEmail();
			String customerName = user.getName();
			long orderId = order.getId();
			LocalDate orderDate = order.getDateAndTime().toLocalDate();
			LocalTime orderTime = order.getDateAndTime().toLocalTime();
			double orderTotal = order.getTotalAmount();
			List<OrderProductAgeColorImageDTO> orderProducts = order.getOrderProducts();

			StringBuilder itemsHtml = new StringBuilder();
			for (OrderProductAgeColorImageDTO product : orderProducts) {
				double subtotal = product.getProductAgeColorImage().getPrice() * product.getOrderQuantity();
				double gst = product.getProductAgeColorImage().getPrice() >= 1000
						? (ConstantLiterals.GST_12_PERCENT.getNumericValue()
								* product.getProductAgeColorImage().getPrice()) / 100
						: (ConstantLiterals.GST_5_PERCENT.getNumericValue()
								* product.getProductAgeColorImage().getPrice()) / 100;
				gst *= product.getOrderQuantity();
				
				String tableContent = """
						<tr>
							<td> %s </td>
							<td> %s </td>
							<td> %s </td>
							<td> %s </td>
							<td> %s </td>
							<td> %s </td>
							<td> %s </td>
						</tr>""".formatted(product.getProductAgeColorImage().getProduct().getName(),
						product.getProductAgeColorImage().getAge().getAgeGroup(),
						product.getProductAgeColorImage().getColors().getColor(),
						product.getProductAgeColorImage().getPrice(), product.getOrderQuantity(), subtotal,
						String.format("%.2f", gst));
				
				itemsHtml.append(tableContent);
			}
			try (var inputStream = Objects.requireNonNull(
					getClass().getResourceAsStream(ConstantLiterals.EMAIL_ORDER_PLACED_HTML_TEMPLATE.getValue()))) {
				String templateContent = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);

				templateContent = templateContent.replace("{{customerName}}", customerName)
						.replace("{{orderId}}", String.valueOf(orderId))
						.replace("{{orderDate}}", orderDate.toString() + " " + orderTime.toString())
						.replace("{{items}}", itemsHtml.toString())
						.replace("{{platformFees}}", String.valueOf(ConstantLiterals.PLATFORM_FEES.getNumericValue()))
						.replace("{{Total amount}}", String.valueOf(orderTotal));

				helper.setFrom(fromEmail);
				helper.setTo(recipient);
				helper.setSubject(ConstantLiterals.LITTLEHAPPINESS_ORDER_CONFIRMATION_EMAIL_SUBJECT.getValue());
				helper.setText(templateContent, true);

				helper.addInline("logo.jpeg", new File(emailLogoPath));
			}
			javaMailSender.send(message);
			return ApiResponse.success(ConstantLiterals.EMAIL_SENT_SUCCESS.getValue(),
					ConstantLiterals.SUCCESS.getValue());
		} catch (Exception e) {
			return ApiResponse.failure(ConstantLiterals.EMAIL_SENDING_FAIL.getValue() + " message: " + e.getMessage());
		}
	}
}
