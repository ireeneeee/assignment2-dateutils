/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package poo.assignment2maven;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import static org.mockito.Mockito.*;

/**
 *
 * @author igdel
 */

public class DateUtilsTest {

    @Test
    public void testIsLeapYear_divisibleBy400_returnsTrue() {
        assertTrue(DateUtils.isLeapYear(2000));
    }

    @Test
    public void testIsLeapYear_divisibleBy100ButNot400_returnsFalse() {
        assertFalse(DateUtils.isLeapYear(1900));
    }

    @Test
    public void testIsLeapYear_divisibleBy4ButNot100_returnsTrue() {
        assertTrue(DateUtils.isLeapYear(2024));
    }

    @Test
    public void testIsLeapYear_notDivisibleBy4_returnsFalse() {
        assertFalse(DateUtils.isLeapYear(2023));
    }

    @Test
    public void testIsLeapYear_invalidYear_throwsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> DateUtils.isLeapYear(0)
        );

        assertEquals("Year must be greater than 0", exception.getMessage());
    }

    @Test
    public void testIsValidISODate_validDate_returnsTrue() {
        assertTrue(DateUtils.isValidISODate("2024-02-29"));
    }

    @Test
    public void testIsValidISODate_invalidLeapDate_returnsFalse() {
        assertFalse(DateUtils.isValidISODate("2023-02-29"));
    }

    @Test
    public void testIsValidISODate_invalidMonth_returnsFalse() {
        assertFalse(DateUtils.isValidISODate("2026-13-10"));
    }

    @Test
    public void testIsValidISODate_wrongFormat_returnsFalse() {
        assertFalse(DateUtils.isValidISODate("10-04-2026"));
    }

    @Test
    public void testIsValidISODate_null_returnsFalse() {
        assertFalse(DateUtils.isValidISODate(null));
    }

    @Test
    public void testIsValidISODate_blank_returnsFalse() {
        assertFalse(DateUtils.isValidISODate(" "));
    }

    @Test
    public void testAddDays_validDate_returnsNewDate() {
        assertEquals("2026-04-06", DateUtils.addDays("2026-04-01", 5));
    }

    @Test
    public void testAddDays_leapYearTransition_returnsCorrectDate() {
        assertEquals("2024-02-29", DateUtils.addDays("2024-02-28", 1));
    }

    @Test
    public void testAddDays_nonLeapYearTransition_returnsCorrectDate() {
        assertEquals("2023-03-01", DateUtils.addDays("2023-02-28", 1));
    }

    @Test
    public void testAddDays_nullDate_throwsCustomException() {
        InvalidDateFormatException exception = assertThrows(
                InvalidDateFormatException.class,
                () -> DateUtils.addDays(null, 3)
        );

        assertEquals("Date cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testAddDays_blankDate_throwsCustomException() {
        InvalidDateFormatException exception = assertThrows(
                InvalidDateFormatException.class,
                () -> DateUtils.addDays(" ", 3)
        );

        assertEquals("Date cannot be null or blank", exception.getMessage());
    }

    @Test
    public void testAddDays_invalidDate_throwsCustomException() {
        InvalidDateFormatException exception = assertThrows(
                InvalidDateFormatException.class,
                () -> DateUtils.addDays("2026-15-10", 3)
        );

        assertEquals("Invalid ISO date format: 2026-15-10", exception.getMessage());
    }

    @Test
    public void testIsWeekend_whenServiceReturnsTrue_returnsTrue() {
        CalendarService service = mock(CalendarService.class);
        LocalDate date = LocalDate.of(2026, 4, 4);

        when(service.isWeekend(date)).thenReturn(true);

        boolean result = DateUtils.isWeekend("2026-04-04", service);

        assertTrue(result);
        verify(service, times(1)).isWeekend(date);
    }

    @Test
    public void testIsWeekend_whenServiceReturnsFalse_returnsFalse() {
        CalendarService service = mock(CalendarService.class);
        LocalDate date = LocalDate.of(2026, 4, 6);

        when(service.isWeekend(date)).thenReturn(false);

        boolean result = DateUtils.isWeekend("2026-04-06", service);

        assertFalse(result);
        verify(service, times(1)).isWeekend(date);
    }

    @Test
    public void testIsWeekend_nullService_throwsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> DateUtils.isWeekend("2026-04-04", null)
        );

        assertEquals("CalendarService cannot be null", exception.getMessage());
    }

    @Test
    public void testIsWeekend_invalidDate_throwsCustomException() {
        CalendarService service = mock(CalendarService.class);

        InvalidDateFormatException exception = assertThrows(
                InvalidDateFormatException.class,
                () -> DateUtils.isWeekend("2026-99-99", service)
        );

        assertEquals("Invalid ISO date format: 2026-99-99", exception.getMessage());
        verify(service, never()).isWeekend(any(LocalDate.class));
        }

    //ECP+BVA
    @Test
    public void testIsLeapYear_minimumValidValue_returnsFalse() {
        assertFalse(DateUtils.isLeapYear(1));
    }

    @Test
    public void testIsLeapYear_justAboveMinimum_returnsFalse() {
        assertFalse(DateUtils.isLeapYear(2));
    }

    @Test
    public void testIsLeapYear_firstLeapYear_returnsTrue() {
        assertTrue(DateUtils.isLeapYear(4));
    }

    @Test
    public void testIsLeapYear_centuryNotDivisibleBy400_returnsFalse() {
        assertFalse(DateUtils.isLeapYear(100));
    }

    @Test
    public void testIsLeapYear_centuryDivisibleBy400_returnsTrue() {
        assertTrue(DateUtils.isLeapYear(400));
    }
    
}
    
