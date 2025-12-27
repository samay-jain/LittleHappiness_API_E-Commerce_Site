package com.endava.littlehappiness.models;

import java.io.Serializable;

/**
 * A generic response model for API responses. This record provides a
 * standardized structure for returning success and failure responses, ensuring
 * consistency across the application.
 * 
 * @param <T> The type of data included in the response.
 * 
 *            This model includes: - A success flag indicating whether the
 *            request was successful. - A message providing additional details
 *            about the response. - Optional data for successful responses.
 * 
 */

public record ApiResponse<T>(boolean success, String message, T data) implements Serializable{

	public static <T> ApiResponse<T> success(String message, T data) {
		return new ApiResponse<>(true, message, data);
	}

	public static <T> ApiResponse<T> failure(String message) {
		return new ApiResponse<>(false, message, null);
	}
}
