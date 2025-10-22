package com.example.spring_boot_starter_architecture.util;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.Date;

/**
 * BaseController provides common response-handling utilities
 * for REST controllers. It standardizes success and error responses
 * across the application, reducing boilerplate code in each controller.
 *
 * @param <T> the type of the data returned in success responses
 */
public class BaseController<T> {

    /**
     * Creates a generic success response with only a message string as data.
     * Useful for simple acknowledgment responses (e.g., "Operation successful").
     *
     * @param data success message or string data
     * @return ResponseEntity containing SuccessMessageResponse and HTTP 200 OK
     */
    protected ResponseEntity<SuccessMessageResponse> success(String data) {
        SuccessMessageResponse successResponse = new SuccessMessageResponse();
        successResponse.setData(data);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    /**
     * Creates a success response containing both data and a descriptive message.
     *
     * @param data    the actual response payload
     * @param message an informational message for the client
     * @return ResponseEntity containing SuccessResponse and HTTP 200 OK
     */
    protected ResponseEntity<SuccessResponse> success(T data, String message) {
        SuccessResponse<T> successResponse = new SuccessResponse<T>();
        successResponse.setData(data);
        successResponse.setMessage(message);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    /**
     * Creates a standardized error response for API exceptions or failures.
     *
     * @param message    error message to return
     * @param httpStatus HTTP status to return
     * @param path       the request path that triggered the error
     * @return ResponseEntity containing ErrorResponse and given HTTP status
     */
    protected ResponseEntity<ErrorResponse> error(String message, HttpStatus httpStatus, String path) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimeStamp(Date.from(Instant.now()));
        errorResponse.setMessage(message);
        errorResponse.setStatusCode(httpStatus.value());
        errorResponse.setPath(path);
        return new ResponseEntity<>(errorResponse, httpStatus);
    }

    /**
     * Creates a standardized error response that includes a custom error code.
     * Useful when your API distinguishes between different application-level errors.
     *
     * @param message    error message to return
     * @param httpStatus HTTP status to return
     * @param errorCode  custom internal error code
     * @param path       the request path that triggered the error
     * @return ResponseEntity containing ErrorResponse and given HTTP status
     */
    protected ResponseEntity<ErrorResponse> error(String message, HttpStatus httpStatus, int errorCode ,String path) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setTimeStamp(Date.from(Instant.now()));
        errorResponse.setMessage(message);
        errorResponse.setStatusCode(httpStatus.value());
        errorResponse.setPath(path);
        errorResponse.setErrorCode(errorCode);
        return new ResponseEntity<>(errorResponse, httpStatus);
    }

}
