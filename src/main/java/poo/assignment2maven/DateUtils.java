/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package poo.assignment2maven;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class DateUtils {

    private static final DateTimeFormatter ISO_FORMATTER =
            DateTimeFormatter.ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);

    private DateUtils() {
        // Prevent instantiation
    }

    public static boolean isLeapYear(int year) {
        if (year < 1) {
            throw new IllegalArgumentException("Year must be greater than 0");
        }

        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }

    public static boolean isValidISODate(String date) {
        if (date == null || date.isBlank()) {
            return false;
        }

        try {
            LocalDate.parse(date, ISO_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static String addDays(String isoDate, int days) {
        LocalDate parsedDate = parseISODateOrThrow(isoDate);
        LocalDate resultDate = parsedDate.plusDays(days);
        return resultDate.format(ISO_FORMATTER);
    }

    public static boolean isWeekend(String isoDate, CalendarService service) {
        if (service == null) {
            throw new IllegalArgumentException("CalendarService cannot be null");
        }

        LocalDate parsedDate = parseISODateOrThrow(isoDate);
        return service.isWeekend(parsedDate);
    }

    private static LocalDate parseISODateOrThrow(String isoDate) {
        if (isoDate == null || isoDate.isBlank()) {
            throw new InvalidDateFormatException("Date cannot be null or blank");
        }

        try {
            return LocalDate.parse(isoDate, ISO_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new InvalidDateFormatException("Invalid ISO date format: " + isoDate);
        }
    }
}
