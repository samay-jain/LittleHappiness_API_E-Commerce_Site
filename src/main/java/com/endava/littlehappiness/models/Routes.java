package com.endava.littlehappiness.models;

/**
 * Contains the declaration of all the routes used throughout the application
 */
public class Routes {

	private Routes() {
	}

	// REQUEST MAPPINGS
	// ADDRESS
	public static final String REQUEST_MAPPING_ADDRESS = "/user/address";
	public static final String ALL = "/all";
	public static final String NEWADDRESS = "/newAddress";
	public static final String EDITADDRESS = "/editAddress";
	public static final String DELETEADDRESS = "/deleteAddress";
	public static final String EDIT_ADDRESS_BY_ID = "/editAddressById";

	// CART
	public static final String REQUEST_MAPPING_CART = "/cart";
	public static final String USERID = "/userId";

	// CARTITEMS
	public static final String REQUEST_MAPPING_CARTITEMS = "/cartItems";
	public static final String ADD_CART_ITEM = "/addCartItem";
	public static final String UPDATE_CART_ITEM = "/updateCartItems";
	public static final String DELETE_ALL_BY_CART_ID = "/deleteByCartId";
	public static final String DELETE_BY_CARTITEM_ID = "/deleteByCartItemId";
	public static final String ISCARTITEM_ALREADY_PRESENT = "/isAlreadyPresent";
	public static final String CART_ITEMS_OF_USER = "/user";
	public static final String CART_ITEMS_QUANTITY_COUNT = "/quantityCount";

	// CATEGORY
	public static final String REQUEST_MAPPING_CATEGORY = "/category";
	public static final String GET_ALL_CATEGORY_NAMES = "/allCategoryNames";

	// IMAGE
	public static final String REQUEST_MAPPING_IMAGE = "/image";
	public static final String IMAGE_FILE_NAME = "/{fileName}";

	// ORDER
	public static final String REQUEST_MAPPING_ORDER = "/order";
	public static final String GET_ORDERS_BY_USERID = "/user";
	public static final String PLACE_NEW_ORDER = "/placeOrder";
	public static final String UPDATE_ORDER = "/updateOrder";
	public static final String DELETE_ORDER_BY_ID = "/deleteOrder";

	// PRODUCTS
	public static final String REQUEST_MAPPING_PRODUCT = "/products";
	public static final String GET_PRODUCT_BY_ID = "/product/{id}";
	public static final String ADD_NEW_PRODUCT = "/addProduct";
	public static final String EDIT_PRODUCT = "/editProduct";
	public static final String GET_ALL_PRODUCTS_ADDED_BY_RETAILER = "/allProductsAddedByRetailer";

	// REVIEW
	public static final String REQUEST_MAPPING_REVIEW = "/review";
	public static final String ADD_REVIEW = "/addReview";
	public static final String EDIT_REVIEW = "/updateReview";
	public static final String DELETE_REVIEW_BY_ID = "/deleteById";

	// USERS
	public static final String REQUEST_MAPPING_USERS = "/user";
	public static final String USER_REGISTRATION = "/register";
	public static final String USER_LOGIN = "/login";
	public static final String UPDATE_USER_PROFILE = "/updateProfile";
	public static final String GET_CARTID_FROM_TOKEN = "/getCartIdFromToken";

	// Age
	public static final String REQUEST_MAPPING_AGE = "/age";

	// Colors
	public static final String REQUEST_MAPPING_COLORS = "/colors";

	// Email
	public static final String REQUEST_MAPPING_EMAIL = "/email";

	// ProductAgeColorImage
	public static final String REQUEST_MAPPING_PRODUCT_AGE_COLOR_IMAGE = "/productAgeColorImage";
	public static final String EDIT_PRODUCT_VARIANT = "/editProductVariant";
	public static final String DELETE_PRODUCT_VARIANT = "/deleteProductVariant";
}
