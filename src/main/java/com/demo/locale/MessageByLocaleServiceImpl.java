package com.demo.locale;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

/**
 * Implementation of {@link MessageByLocaleService} using Spring's
 * {@link MessageSource} and {@link LocaleContextHolder}.
 *
 * Author: Krish Patel <br/>
 * Date : 02-Dec-2026
 */
@Component
@RequiredArgsConstructor
public class MessageByLocaleServiceImpl implements MessageByLocaleService {

	private final MessageSource messageSource;

	/**
	 * Retrieves the localized message for the current thread's locale (defaults to
	 * English).
	 *
	 * @param id  message property key
	 * @param arg optional placeholder arguments
	 * @return localized message text
	 */
	@Override
	public String getMessage(final String id, final Object[] arg) {
		final Locale locale = LocaleContextHolder.getLocale();
		return messageSource.getMessage(id, arg, locale);
	}
}