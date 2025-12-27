package com.endava.littlehappiness.models;

/**
 * Contains the declaration of all the constants used throughout the application
 */
public enum ConstantLiterals {

	// COMMON
	INVAID_INPUT("Invalid input!"), TOKEN_GENERATED_SUCCESS("Token is generated successfully!"),
	TOKEN_VALIDATION_FAILED("Token validation failed!"),

	// USER RELATED MESSAGES
	AUTHENTICATION_SUCCESSFULL("successfully authenticated!"),
	USER_FETCHED_SUCCESS("User details are fetched successfully!"), USER_CREATED("User is created successfully!"),
	USER_DETAILS_UPDATED("User details are updated successfully!"), USER_DELETED("User is deleted successfully!"),

	INVALID_CREDENTIALS("User not found!, Please enter valid credentials!"), USER_NOT_FOUND("User not found!"),
	USER_ALREADY_EXISTS(
			"User with this email or mobile no is already exists, Please try with different email or mobile no."),
	USER_DETAILS_UPDATE_FAIL("Failed to update user details!"), USER_CREATE_FAIL("Failed to create a new user!"),

	// PRODUCT RELATED MESSAGES
	PRODUCT_NOT_FOUND("Product not found!"), PRODUCTS_FETCHED_SUCCESS("Products are fetched successfully!"),
	PRODUCT_SAVED_SUCCESS("Product saved successfully!"), PRODUCT_DELETED_SUCCESS("Product is deleted successfully!"),
	PRODUCT_FETCHED_SUCCESS("Product is fetched successfully!"), PRODUCT_SAVE_FAIL("Unable to save the product!"),
	PRODUCT_UPDATE_FAIL("Unable to update product details!"),
	PRODUCT_UPDATE_SUCCESS("Product details are updated successfully!"),
	IMAGE_EXCEPTION("IO Exception occurred while converting image to bytes!"),
	PRODUCT_VARIANT_ADDED_SUCCESS("Product variant is added successfully!"),
	PRODUCT_VARIANT_ADD_FAILURE("Failed to add product variant!"), PRODUCT_FETCH_FAIL("Failed to fetch products!"),

	// CATEGORY RELATED MESSAGES
	CATEGORY_NOT_FOUND("Category not found!"), CATEGORY_FETCHED_SUCCESS("Categories are fetched successfully!"),
	CATEGORY_FETCH_FAIL("Failed to fetch categories!"), CATEGORY_DELETE_FAIL("Fail to delete category!"),
	CATEGORY_DELETE_SUCCESS("Category is deleted successfully!"),

	// ADDRESS RELATED MESSAGES
	ADDRESS_NOT_FOUND("Address not found!"), ADDRESS_FETCHED_SUCCESS("Addresses are fetched successfully!"),
	ADDRESS_SAVED_SUCCESS("Address saved successfully!"), ADDRESS_DELETED_SUCCESS("Address is deleted successfully!"),
	ADDRESS_SAVED_FAIL("Address is not saved!"), ADDRESS_UPDATE_FAIL("Unable to update address!"),

	// CART RELATED MESSAGES
	CART_FETCHED_SUCCESS("Cart is fetched successfully!"), CART_FETCH_FAIL("Unable to fetch cart!"),
	CARTID_FETCHED_SUCCESS("CartId is fetched successfully!"), CARTID_FETCH_FAIL("Unable to fetch cartId!"),
	CART_NOT_FOUND("Cart not found!"),

	// CARTITEMS RELATED MESSAGES
	CARTITEMS_FETCHED_SUCCESS("CartItems are fetched successfully!"),
	CARTITEM_ADDED_SUCCESS("CartItem is added successfully!"), CARTITEM_ADD_FAIL("Unable to add cartItem!"),
	CARTITEMS_DELETED_SUCCESS("CartItems are deleted successfully!"),
	CARTITEM_DELETED_SUCCESS("CartItem is deleted successfully!"), CARTITEM_DELETE_FAIL("Unable to delete cartItem!"),
	CARTITEM_UPDATED_SUCCESS("CartItems are updated successfully!"), CARTITEM_UPDATE_FAIL("Unable to update cartItem!"),
	CARTITEM_FIND_OPERATION_SUCCESS("Search operation successfull!"), CARTITEM_FETCH_FAIL("Unable to fetch cartItems!"),
	CARTITEM_COUNT_FETCH_SUCCESS("CartItem count is fetched successfully!"),
	CARTITEM_COUNT_FETCH_FAILURE("Failed to fetch cartItem count!"),

	// IMAGE RELATED MESSAGES
	IMAGE_FETCHED_SUCCESS("Image is fetched successfully!"), IMAGE_FETCH_FAILED("Image can't be fetched!"),

	// ORDERS RELATED MESSAGES
	ORDERS_FETCHED_SUCCESS("Orders are fetched successfully!"), ORDER_PLACED_SUCCESS("Order is placed successfully!"),
	ORDER_DELETED_SUCCESS("Order is deleted successfully!"),
	ORDER_UPDATE_SUCCESS("Order details are updated successfully!"),

	ORDER_FETCH_FAIL("Unable to fetch Orders!"), ORDER_PLACE_FAIL("Unable to place order!"),
	ORDER_UPDATE_FAIL("Unable to update order!"),

	ORDERS_NOT_FOUND("Orders not found!"),

	LITTLEHAPPINESS_ORDER_CONFIRMATION_EMAIL_SUBJECT("LittleHappiness order successful!"),

	// REVIEW RELATED MESSAGES
	REVIEW_ADDED_SUCCESS("Review is added successfully!"), REVIEW_UPDATED_SUCCESS("Review is updated successfully!"),
	REVIEW_DELETED_SUCCESS("Review is deleted successfully!"),

	REVIEW_ADD_FAIL("Unable to add review!"), REVIEW_UPDATE_FAIL("Unable to update review!"),
	REVIEW_DELETE_FAIL("Unable to delete the review!"),

	// AGE RELATED MESSAGES
	AGELIST_FETCHED_SUCCESS("Age list is fetched successfully!"), AGELIST_FETCH_FAIL("Failed to fetch ageList"),

	// COLORS RELATED MESSAGES
	COLORS_FETCHED_SUCCESS("Colors list is fetched successfully!"), COLORS_FETCH_FAIL("Failed to fetch colors list!"),

	// EMAIL RELATED MESSAGES
	EMAIL_SENDING_FAIL("Failed to sent email!"), EMAIL_SENT_SUCCESS("Email is sent successfully!"),

	EMAIL_ORDER_PLACED_HTML_TEMPLATE("/templates/EmailTemplate/OrderPlaced.html"), TABLE_ROW_OPEN_TAG("<tr>"),
	TABLE_DATA_OPEN_TAG("<td>"), TABLE_ROW_CLOSE_TAG("</tr>"), TABLE_DATA_CLOSE_TAG("</td>"),

	// COMMON CONSTANTS
	AUTHORIZATION_HEADER("Authorization"), BEARER_SPACE("Bearer "), CREATED_BY_SYSTEM("System"),
	UPDATED_BY_UNKNOWN("Unknown"), BCRYPT_PASSWORD_ENCODER_STRENGTH(12),

	SUCCESS("success"),

	GST_5_PERCENT(5), GST_12_PERCENT(12), PLATFORM_FEES_TEXT("Platform fees: "), PLATFORM_FEES(10),

	HMACSHA256(
			"HmacSHA256"),

	// ERRORS
	SOME_ERROR_OCCURRED("Unknown error occurred: "), UNABLE_TO_UPLOAD_IMAGE("Error occurred while uploading image!"),

	// RETAILER
	RETAILER_NOT_FOUND("Retailer not found!");

	private String value;
	private int intValue;

	ConstantLiterals(String defaultValue) {
		this.value = defaultValue;
	}

	ConstantLiterals(int defaultIntValue) {
		this.intValue = defaultIntValue;
	}

	public String getValue() {
		return value;
	}

	public int getNumericValue() {
		return intValue;
	}
}
