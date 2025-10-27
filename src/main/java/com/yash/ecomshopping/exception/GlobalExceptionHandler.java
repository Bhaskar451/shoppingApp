/*
 * package com.yash.ecomshopping.exception;
 * 
 * import org.springframework.http.HttpHeaders; import
 * org.springframework.http.HttpStatus; import
 * org.springframework.http.ResponseEntity; import
 * org.springframework.http.converter.HttpMessageNotReadableException; import
 * org.springframework.security.access.AccessDeniedException; import
 * org.springframework.security.core.AuthenticationException; import
 * org.springframework.validation.FieldError; import
 * org.springframework.web.HttpMediaTypeNotSupportedException; import
 * org.springframework.web.bind.MethodArgumentNotValidException; import
 * org.springframework.web.bind.MissingServletRequestParameterException; import
 * org.springframework.web.bind.annotation.ExceptionHandler; import
 * org.springframework.web.bind.annotation.RestControllerAdvice; import
 * org.springframework.web.context.request.WebRequest; import
 * org.springframework.web.method.annotation.
 * MethodArgumentTypeMismatchException; import
 * org.springframework.web.servlet.mvc.method.annotation.
 * ResponseEntityExceptionHandler;
 * 
 * import javax.validation.ConstraintViolationException; import
 * java.time.LocalDateTime; import java.util.List; import
 * java.util.stream.Collectors;
 * 
 *//**
	 * Centralized exception handler that converts exceptions into consistent HTTP
	 * responses.
	 * <p>
	 * Handles: - ResourceNotFoundException -> 404 Not Found - Validation and
	 * binding exceptions -> 400 Bad Request (with details) -
	 * Authentication/Authorization exceptions -> 401/403 - Common request parsing
	 * errors -> 400 Bad Request - IllegalArgument/IllegalState -> 400 Bad Request -
	 * Fallback for unexpected exceptions -> 500 Internal Server Error
	 * </p>
	 * Author: Bhaskar
	 */
/*
 * @RestControllerAdvice public class GlobalExceptionHandler extends
 * ResponseEntityExceptionHandler {
 * 
 *//**
	 * Standard API error payload returned to clients.
	 */
/*
 * public static class ApiError { private final LocalDateTime timestamp =
 * LocalDateTime.now(); private final int status; private final String error;
 * private final String message; private final String path; private final
 * List<String> details;
 * 
 * public ApiError(HttpStatus status, String message, String path, List<String>
 * details) { this.status = status.value(); this.error =
 * status.getReasonPhrase(); this.message = message; this.path = path;
 * this.details = details; }
 * 
 * public LocalDateTime getTimestamp() { return timestamp; }
 * 
 * public int getStatus() { return status; }
 * 
 * public String getError() { return error; }
 * 
 * public String getMessage() { return message; }
 * 
 * public String getPath() { return path; }
 * 
 * public List<String> getDetails() { return details; } }
 * 
 *//**
	 * Handle ResourceNotFoundException -> 404 Not Found.
	 */
/*
 * @ExceptionHandler(ResourceNotFoundException.class) protected
 * ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException ex,
 * WebRequest request) { ApiError body = new ApiError(HttpStatus.NOT_FOUND,
 * ex.getMessage(), getPath(request), null); return new ResponseEntity<>(body,
 * HttpStatus.NOT_FOUND); }
 * 
 *//**
	 * Handle validation errors from @Valid annotated request bodies -> 400 Bad
	 * Request.
	 */
/*
 * @Override protected ResponseEntity<Object> handleMethodArgumentNotValid(
 * MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatus status,
 * WebRequest request) {
 * 
 * List<String> fieldErrors = ex.getBindingResult() .getFieldErrors() .stream()
 * .map(f -> f.getField() + ": " + defaultFieldMessage(f))
 * .collect(Collectors.toList());
 * 
 * ApiError body = new ApiError(HttpStatus.BAD_REQUEST, "Validation failed",
 * getPath(request), fieldErrors); return new ResponseEntity<>(body,
 * HttpStatus.BAD_REQUEST); }
 * 
 * private String defaultFieldMessage(FieldError f) { return
 * f.getDefaultMessage() != null ? f.getDefaultMessage() : "invalid"; }
 * 
 *//**
	 * Handle malformed JSON or unreadable message -> 400 Bad Request.
	 */
/*
 * @Override protected ResponseEntity<Object> handleHttpMessageNotReadable(
 * HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatus status,
 * WebRequest request) {
 * 
 * ApiError body = new ApiError(HttpStatus.BAD_REQUEST,
 * "Malformed request body", getPath(request),
 * List.of(ex.getMostSpecificCause().getMessage())); return new
 * ResponseEntity<>(body, HttpStatus.BAD_REQUEST); }
 * 
 *//**
	 * Handle missing request parameters -> 400 Bad Request.
	 */
/*
 * @Override protected ResponseEntity<Object>
 * handleMissingServletRequestParameter( MissingServletRequestParameterException
 * ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
 * 
 * String message = ex.getParameterName() + " parameter is missing"; ApiError
 * body = new ApiError(HttpStatus.BAD_REQUEST, message, getPath(request), null);
 * return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST); }
 * 
 *//**
	 * Handle media type not supported -> 415 Unsupported Media Type.
	 */
/*
 * @Override protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(
 * HttpMediaTypeNotSupportedException ex, HttpHeaders headers, HttpStatus
 * status, WebRequest request) {
 * 
 * String supported =
 * ex.getSupportedMediaTypes().stream().map(Object::toString).collect(Collectors
 * .joining(", ")); String message = ex.getContentType() +
 * " not supported. Supported: " + supported; ApiError body = new
 * ApiError(HttpStatus.UNSUPPORTED_MEDIA_TYPE, message, getPath(request), null);
 * return new ResponseEntity<>(body, HttpStatus.UNSUPPORTED_MEDIA_TYPE); }
 * 
 *//**
	 * Handle type mismatch for method arguments -> 400 Bad Request.
	 */
/*
 * @ExceptionHandler({ MethodArgumentTypeMismatchException.class }) protected
 * ResponseEntity<ApiError>
 * handleTypeMismatch(MethodArgumentTypeMismatchException ex, WebRequest
 * request) { String message =
 * String.format("Parameter '%s' has invalid value '%s'", ex.getName(),
 * ex.getValue()); ApiError body = new ApiError(HttpStatus.BAD_REQUEST, message,
 * getPath(request), null); return new ResponseEntity<>(body,
 * HttpStatus.BAD_REQUEST); }
 * 
 *//**
	 * Handle constraint violations (e.g., @Validated on method parameters) -> 400
	 * Bad Request.
	 */
/*
 * @ExceptionHandler(ConstraintViolationException.class) protected
 * ResponseEntity<ApiError>
 * handleConstraintViolation(ConstraintViolationException ex, WebRequest
 * request) { List<String> details = ex.getConstraintViolations() .stream()
 * .map(v -> v.getPropertyPath() + ": " + v.getMessage())
 * .collect(Collectors.toList());
 * 
 * ApiError body = new ApiError(HttpStatus.BAD_REQUEST, "Validation failed",
 * getPath(request), details); return new ResponseEntity<>(body,
 * HttpStatus.BAD_REQUEST); }
 * 
 *//**
	 * Handle IllegalArgumentException and IllegalStateException -> 400 Bad Request.
	 */
/*
 * @ExceptionHandler({ IllegalArgumentException.class,
 * IllegalStateException.class }) protected ResponseEntity<ApiError>
 * handleIllegalArgs(RuntimeException ex, WebRequest request) { ApiError body =
 * new ApiError(HttpStatus.BAD_REQUEST, ex.getMessage(), getPath(request),
 * null); return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST); }
 * 
 *//**
	 * Handle access denied (authorization) -> 403 Forbidden.
	 */
/*
 * @ExceptionHandler(AccessDeniedException.class) protected
 * ResponseEntity<ApiError> handleAccessDenied(AccessDeniedException ex,
 * WebRequest request) { ApiError body = new ApiError(HttpStatus.FORBIDDEN,
 * "Access denied", getPath(request), List.of(ex.getMessage())); return new
 * ResponseEntity<>(body, HttpStatus.FORBIDDEN); }
 * 
 *//**
	 * Handle authentication exceptions (unauthenticated) -> 401 Unauthorized.
	 */
/*
 * @ExceptionHandler(AuthenticationException.class) protected
 * ResponseEntity<ApiError> handleAuthentication(AuthenticationException ex,
 * WebRequest request) { ApiError body = new ApiError(HttpStatus.UNAUTHORIZED,
 * "Authentication failed", getPath(request), List.of(ex.getMessage())); return
 * new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED); }
 * 
 *//**
	 * Fallback handler for any unhandled exceptions -> 500 Internal Server Error.
	 */
/*
 * @ExceptionHandler(Exception.class) protected ResponseEntity<ApiError>
 * handleAllUncaught(Exception ex, WebRequest request) { // In production
 * consider logging the stack trace and returning a correlation id instead of
 * exception message. ApiError body = new
 * ApiError(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred",
 * getPath(request), List.of(ex.getMessage())); return new
 * ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR); }
 * 
 *//**
	 * Utility to extract path description from WebRequest.
	 *//*
		 * private String getPath(WebRequest request) { return
		 * request.getDescription(false).replace("uri=", ""); } }
		 */