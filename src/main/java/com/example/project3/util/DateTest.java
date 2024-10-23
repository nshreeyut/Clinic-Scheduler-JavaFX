package com.example.project3.util;

import static org.junit.Assert.*;
import org.junit.Test;

public class DateTest {

    @Test
    public void isValid() {
        // Valid dates
        Date validDate1 = new Date(2023, 5, 15); // May 15, 2023 - Normal date
        assertTrue(validDate1.isValid());
        Date validDate2 = new Date(2024, 2, 29); // February 29, 2024 - Leap year
        assertTrue(validDate2.isValid());

        // Invalid dates
        Date invalidDate1 = new Date(2023, 4, 31); // April 31, 2023 - April has 30 days
        assertFalse(invalidDate1.isValid());
        Date invalidDate2 = new Date(2021, 2, 29); // February 29, 2021 - Not a leap year
        assertFalse(invalidDate2.isValid());
        Date invalidDate3 = new Date(2023, 13, 10); // Month 13 - Invalid month
        assertFalse(invalidDate3.isValid());
        Date invalidDate4 = new Date(2023, 6, 0); // Day 0 - Invalid day
        assertFalse(invalidDate4.isValid());
    }
}