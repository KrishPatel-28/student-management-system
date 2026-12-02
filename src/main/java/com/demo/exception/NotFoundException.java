package com.demo.exception;

import org.springframework.http.HttpStatus;

/**
 * Checked exception thrown when a requested entity cannot be found (HTTP 404
 * Not Found).
 *
 * Author: Kody Technolab Ltd. <br/>
 * Date : 09-May-2024
 */
public class NotFoundException extends BaseException {

	private static final long serialVersionUID = 1078459876172624345L;
	private static final HttpStatus status = HttpStatus.NOT_FOUND;

	public NotFoundException() {
	}

	/**
	 * @param message error description
	 * @param cause   root cause throwable
	 */
	public NotFoundException(final String message, final Throwable cause) {
		super(status, message, cause);
	}

	/**
	 * @param message error description
	 */
	public NotFoundException(final String message) {
		super(status, message);
	}

	/**
	 * @param cause root cause throwable
	 */
	public NotFoundException(final Throwable cause) {
		super(status, cause);
	}

}