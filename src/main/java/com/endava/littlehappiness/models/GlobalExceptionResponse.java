package com.endava.littlehappiness.models;

import java.time.LocalDateTime;

/**
 * Represents a standardized response model for handling global exceptions in
 * the application. This class is used to return error details when an exception
 * occurs, including the timestamp, error message, and HTTP status code.
 * 
 * This model ensures consistency in error responses throughout the application.
 * 
 */

public record GlobalExceptionResponse(LocalDateTime timestamp, String errorMessage, int errorCode) {
}
