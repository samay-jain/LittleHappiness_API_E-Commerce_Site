package com.endava.littlehappiness.service.impl;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.dtos.OrderProductAgeColorImageDTO;
import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.dtos.TransactionsDTO;
import com.endava.littlehappiness.entities.OrderProductAgeColorImage;
import com.endava.littlehappiness.entities.Orders;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.mapper.AddressMapper;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.mapper.ImagesMapper;
import com.endava.littlehappiness.mapper.InvoiceMapper;
import com.endava.littlehappiness.mapper.OrderProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.OrdersMapper;
import com.endava.littlehappiness.mapper.ProductAgeColorImageMapper;
import com.endava.littlehappiness.mapper.ProductMapper;
import com.endava.littlehappiness.mapper.ReviewMapper;
import com.endava.littlehappiness.mapper.TransactionsMapper;
import com.endava.littlehappiness.mapper.UsersMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.models.ImageUtil;
import com.endava.littlehappiness.repositories.OrdersRepository;
import com.endava.littlehappiness.service.OrderService;
import com.endava.littlehappiness.service.impl.helper.UserHelperServiceImpl;

import lombok.AllArgsConstructor;

/**
 * Deals with all the operations related to the orders entity and repository
 * Implements OrderService interface
 */
@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final OrdersMapper ordersMapper;
	private final OrderProductAgeColorImageMapper orderProductAgeColorImageMapper;
	private final ProductAgeColorImageMapper productAgeColorImageMapper;
	private final TransactionsMapper transactionsMapper;
	private final OrdersRepository ordersRepository;
	private final UsersMapper usersMapper;
	private final AgeMapper ageMapper;
	private final ColorsMapper colorsMapper;
	private final ImagesMapper imagesMapper;
	private final ProductMapper productMapper;
	private final ReviewMapper reviewMapper;
	private final AddressMapper addressMapper;
	private final InvoiceMapper invoiceMapper;
	private final UserHelperServiceImpl userHelperService;

	/**
	 * Fetches and returns all the orders placed by the single user.
	 * 
	 * @return ApiResponse<List<OrdersDTO>> - for success ApiResponse of list of all
	 *         Orders placed by the user. - for failure ApiResponse containing an
	 *         error message.
	 */
	@Override
	public ApiResponse<List<OrdersDTO>> getAllOrdersOfUser() {		
		long userId = userHelperService.getUserId();
		if (userId == 0)
			return ApiResponse.failure(ConstantLiterals.USER_NOT_FOUND.getValue());

		List<Orders> ordersList = userHelperService.getOrdersList();
		if (ordersList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.ORDER_FETCH_FAIL.getValue());

		List<OrdersDTO> ordersDTOs = ordersList.stream().map(order -> {
			OrdersDTO dto = ordersMapper.toOrdersDTO(order);
						
			dto.setUser(usersMapper.toUsersDTO(order.getUser()));
			dto.setReview(order.getReview().stream().map(reviewMapper::toReviewDTO).toList());
			dto.setAddress(addressMapper.toAddressDTO(order.getAddress()));

			dto.setInvoice(invoiceMapper.toInvoiceDTO(order.getInvoice()));

			dto.setOrderProducts(order.getOrderProducts().stream().map(orderProduct -> {
				var orderProductAgeColorImageDTO = orderProductAgeColorImageMapper
						.toOrderProductDTO(orderProduct);
				orderProductAgeColorImageDTO.setProductAgeColorImage(
						productAgeColorImageMapper.toProductAgeColorImageDTO(orderProduct.getProductAgeColorImage()));

				orderProductAgeColorImageDTO.getProductAgeColorImage()
						.setAge(ageMapper.toAgeDTO(orderProduct.getProductAgeColorImage().getAge()));
				orderProductAgeColorImageDTO.getProductAgeColorImage()
						.setColors(colorsMapper.toColorsDTO(orderProduct.getProductAgeColorImage().getColors()));
				
				ImagesDTO imagesDTO = imagesMapper.toImagesDTO(orderProduct.getProductAgeColorImage().getImage());
				try {
					imagesDTO.setImage(ImageUtil.decompressImage(imagesDTO.getImage()));
				} catch (Exception e) {
					e.getMessage();
				}
				orderProductAgeColorImageDTO.getProductAgeColorImage()
						.setImage(imagesDTO);
				
				orderProductAgeColorImageDTO.getProductAgeColorImage()
						.setProduct(productMapper.toProductDTO(orderProduct.getProductAgeColorImage().getProduct()));
				return orderProductAgeColorImageDTO;
			}).toList());
			return dto;
		}).toList();
		return ApiResponse.success(ConstantLiterals.ORDERS_FETCHED_SUCCESS.getValue(), ordersDTOs);
	}

	/**
	 * Creates and saves the newly created order in to the database
	 * 
	 * @param ordersDTO orderDTO is the order data object to be saved into the
	 *                  database
	 * @return ApiResponse<OrdersDTO> - for success ApiResponse containing saved
	 *         order - for failure ApiResponse containing an error message.
	 */
	@Override
	public ApiResponse<OrdersDTO> createOrder(OrdersDTO ordersDTO) {

		if (Optional.ofNullable(ordersDTO).isEmpty())
			return ApiResponse.failure(ConstantLiterals.ORDER_PLACE_FAIL.getValue());

		long userId = userHelperService.getUserId();

		Orders orders = ordersMapper.toOrders(ordersDTO);
		orders.setCreatedBy(userId);
		orders.setCreatedOn(LocalDateTime.now());
		orders.setDateAndTime(LocalDateTime.now());

		Users users = new Users();
		users.setId(userId);

		orders.setUser(users);
		orders.setAddress(addressMapper.toAddress(ordersDTO.getAddress()));
		
		List<TransactionsDTO> transactions = Optional.ofNullable(ordersDTO.getTransactions()).orElse(Collections.emptyList());
		orders.setTransactions(transactions.stream().map(transactionsMapper::toTransactions).toList());

		orders.getTransactions().forEach(transaction -> transaction.setOrder(orders));

		orders.setInvoice(invoiceMapper.toInvoice(ordersDTO.getInvoice()));
		orders.getInvoice().setOrder(orders);

		orders.setOrderProducts(Optional.ofNullable(ordersDTO.getOrderProducts())
		        .orElse(Collections.emptyList()).stream().map(orderProduct -> {
			OrderProductAgeColorImage orderProductAgeColorImage = orderProductAgeColorImageMapper
					.toOrderProduct(orderProduct);
			orderProductAgeColorImage.setProductAgeColorImage(
					productAgeColorImageMapper.toProductAgeColorImage(orderProduct.getProductAgeColorImage()));
			return orderProductAgeColorImage;
		}).toList());
		orders.getOrderProducts().forEach(orderProduct -> orderProduct.setOrder(orders));

		Orders savedOrders = ordersRepository.save(orders);

		OrdersDTO savedDto = ordersMapper.toOrdersDTO(savedOrders);
		savedDto.setTransactions(
				savedOrders.getTransactions().stream().map(transactionsMapper::toTransactionsDTO).toList());

		savedDto.setOrderProducts(Optional.ofNullable(ordersDTO.getOrderProducts())
        .orElse(Collections.emptyList()).stream().map(orderProduct -> {
			OrderProductAgeColorImageDTO dto = orderProduct;
			dto.setProductAgeColorImage(orderProduct.getProductAgeColorImage());
			dto.getProductAgeColorImage().setProduct(orderProduct.getProductAgeColorImage().getProduct());
			dto.getProductAgeColorImage().setAge(orderProduct.getProductAgeColorImage().getAge());
			dto.getProductAgeColorImage().setColors(orderProduct.getProductAgeColorImage().getColors());
			return dto;
		}).toList());
		return ApiResponse.success(ConstantLiterals.ORDER_PLACED_SUCCESS.getValue(), savedDto);
	}
}
