package com.demo.exception;

import org.springframework.http.HttpStatus;

/**
 * Checked exception thrown when custom business validation fails (HTTP 400 Bad
 * Request).
 *
 * Author: Kody Technolab Ltd. <br/>
 * Date : 13-May-2024
 */
public class ValidationException extends BaseException {

	private static final long serialVersionUID = 3404298376709145702L;
	private static final HttpStatus status = HttpStatus.BAD_REQUEST;

	public ValidationException() {
	}

	/**
	 * @param message error description
	 * @param cause   root cause throwable
	 */
	public ValidationException(final String message, final Throwable cause) {
		super(status, message, cause);
	}

	/**
	 * @param message error description
	 */
	public ValidationException(final String message) {
		super(status, message);
	}

	/**
	 * @param cause root cause throwable
	 */
	public ValidationException(final Throwable cause) {
		super(status, cause);
	}

}