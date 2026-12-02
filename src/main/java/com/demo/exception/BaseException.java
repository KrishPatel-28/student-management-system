package com.demo.exception;

import org.springframework.http.HttpStatus;

/**
 * Base checked exception carrying an associated {@link HttpStatus} for API
 * error responses.
 *
 * Author: Kody Technolab Ltd. <br/>
 * Date : 13-May-2024
 */
public class BaseException extends Exception {

	private static final long serialVersionUID = -7467098008219930586L;

	/** HTTP status code associated with this exception. */
	private final HttpStatus status;

	/**
	 * Defaults to HTTP 500 Internal Server Error.
	 */
	public BaseException() {
		status = HttpStatus.INTERNAL_SERVER_ERROR;
	}

	/**
	 * @param status  HTTP status code
	 * @param message error description
	 * @param cause   root cause throwable
	 */
	public BaseException(final HttpStatus status, final String message, final Throwable cause) {
		super(message, cause);
		this.status = status;
	}

	/**
	 * @param status  HTTP status code
	 * @param message error description
	 */
	public BaseException(final HttpStatus status, final String message) {
		super(message);
		this.status = status;
	}

	/**
	 * @param status HTTP status code
	 * @param cause  root cause throwable
	 */
	public BaseException(final HttpStatus status, final Throwable cause) {
		super(cause);
		this.status = status;
	}

	public HttpStatus getStatus() {
		return status;
	}
}