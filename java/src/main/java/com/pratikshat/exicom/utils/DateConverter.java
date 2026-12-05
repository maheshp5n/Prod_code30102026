package com.pratikshat.exicom.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;

public class DateConverter {

	private static final String[] LEGACY_PATTERNS = {
			"yyyy-MM-dd'T'HH:mm:ss.SSS'Z'",
			"yyyy-MM-dd'T'HH:mm:ss'Z'",
			"yyyy-MM-dd'T'HH:mm'Z'",
			"yyyy-MM-dd HH:mm:ss",
			"yyyy-MM-dd HH:mm",
			"yyyy-MM-dd",
			"dd-MM-yyyy",
			"yyyy/MM/dd",
			"dd/MM/yyyy",
			"MM/dd/yyyy",
			"M/dd/yy"
	};

	public static Date convertToDate(String dateInString) {
		if (dateInString == null) {
			return null;
		}
		String trimmed = dateInString.trim();
		if (trimmed.isEmpty() || "null".equalsIgnoreCase(trimmed) || "undefined".equalsIgnoreCase(trimmed)) {
			return null;
		}

		// Epoch milliseconds / seconds
		if (trimmed.matches("^\\d{10,13}$")) {
			try {
				long raw = Long.parseLong(trimmed);
				return new Date(trimmed.length() == 10 ? raw * 1000L : raw);
			} catch (NumberFormatException ignored) {
			}
		}

		// Standard ISO-8601 UTC ('Z')
		try {
			return Date.from(Instant.parse(trimmed));
		} catch (Exception ignored) {
		}

		// ISO-8601 with explicit timezone offset (e.g. +00:00, +05:30)
		try {
			return Date.from(OffsetDateTime.parse(trimmed, DateTimeFormatter.ISO_OFFSET_DATE_TIME).toInstant());
		} catch (Exception ignored) {
		}

		// Local date-only yyyy-MM-dd
		if (trimmed.matches("^\\d{4}-\\d{2}-\\d{2}$")) {
			try {
				LocalDate localDate = LocalDate.parse(trimmed);
				return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
			} catch (Exception ignored) {
			}
		}

		// Local ISO datetime without offset
		try {
			LocalDateTime ldt = LocalDateTime.parse(trimmed, DateTimeFormatter.ISO_LOCAL_DATE_TIME);
			return Date.from(ldt.atZone(ZoneId.systemDefault()).toInstant());
		} catch (Exception ignored) {
		}

		// Fallback to thread-safe per-call SimpleDateFormat patterns
		for (String pattern : LEGACY_PATTERNS) {
			try {
				SimpleDateFormat sdf = new SimpleDateFormat(pattern, Locale.ENGLISH);
				sdf.setLenient(false);
				if (pattern.endsWith("'Z'")) {
					sdf.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
				}
				return sdf.parse(trimmed);
			} catch (ParseException ignored) {
			}
		}

		return null;
	}

	public static String changeDateToISOString(Date date) {
		if (date == null) {
			return "";
		}
		return DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm'Z'")
				.withZone(ZoneOffset.UTC)
				.format(date.toInstant());
	}
}
