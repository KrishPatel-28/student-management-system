package com.demo.locale;

/**
 * Service interface for retrieving localized messages from resource bundles.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
public interface MessageByLocaleService {

	/**
	 * Resolves a localized message by property key using the active request locale.
	 *
	 * @param id  message property key
	 * @param arg optional placeholder arguments
	 * @return localized message string
	 */
	String getMessage(String id, Object[] arg);
}