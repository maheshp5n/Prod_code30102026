package com.pratikshat.exicom.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.junit.jupiter.api.Test;

public class DateConverterTest {

	@Test
	void parsesIsoUtcFormatsAccurately() {
		Instant expectedMs = Instant.parse("2026-12-05T10:30:00.000Z");
		assertEquals(Date.from(expectedMs), DateConverter.convertToDate("2026-12-05T10:30:00.000Z"));
		assertEquals(Date.from(expectedMs), DateConverter.convertToDate("2026-12-05T10:30:00Z"));
		assertEquals(Date.from(expectedMs), DateConverter.convertToDate("2026-12-05T10:30Z"));
	}

	@Test
	void parsesIsoOffsetFormatsAccurately() {
		Instant expected = Instant.parse("2026-12-05T12:00:00.000Z");
		assertEquals(Date.from(expected), DateConverter.convertToDate("2026-12-05T12:00:00.000+00:00"));
		assertEquals(Date.from(expected), DateConverter.convertToDate("2026-12-05T17:30:00+05:30"));
	}

	@Test
	void parsesCommonDateFormats() {
		Date d1 = DateConverter.convertToDate("2026-12-05");
		assertNotNull(d1);
		LocalDate ld1 = d1.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		assertEquals(LocalDate.of(2026, 12, 5), ld1);

		Date d2 = DateConverter.convertToDate("05-12-2026");
		assertNotNull(d2);
		LocalDate ld2 = d2.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		assertEquals(LocalDate.of(2026, 12, 5), ld2);

		assertNotNull(DateConverter.convertToDate("2026-12-05 14:25:00"));
		assertNotNull(DateConverter.convertToDate("2026/12/05"));
		assertNotNull(DateConverter.convertToDate("12/05/2026"));
		assertNotNull(DateConverter.convertToDate("1796470200000"));
	}

	@Test
	void handlesNullAndBlankInputsSafely() {
		assertNull(DateConverter.convertToDate(null));
		assertNull(DateConverter.convertToDate(""));
		assertNull(DateConverter.convertToDate("   "));
		assertNull(DateConverter.convertToDate("null"));
		assertNull(DateConverter.convertToDate("undefined"));
		assertEquals("", DateConverter.changeDateToISOString(null));
	}

	@Test
	void formatsIsoUtcString() {
		Date dt = Date.from(Instant.parse("2026-12-05T06:30:00Z"));
		assertEquals("2026-12-05T06:30Z", DateConverter.changeDateToISOString(dt));
	}
}
