/**
 *   Copyright (C) 2026 LvivCoffeeCoders team.
 */
package org.mdcfg;

import org.junit.Test;
import org.mdcfg.utils.StringUtils;

import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class StringUtilsTest {

    @Test
    public void testIsBlank() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank(" \t\n"));
        assertFalse(StringUtils.isBlank(" a "));
        assertTrue(StringUtils.isNotBlank("a"));
        assertFalse(StringUtils.isNotBlank(null));
    }

    @Test
    public void testIsNumber() {
        for (String number : List.of("0", "12", "-12", "+12", "1.5", "1.", ".5", "01.5", "1e5", "1.5E-3",
                "12L", "1.5f", "1d", "0x1F", "-0XaB", "010")) {
            assertTrue(number, StringUtils.isNumber(number));
        }
    }

    @Test
    public void testIsNotNumber() {
        assertFalse(StringUtils.isNumber(null));
        for (String notNumber : List.of("", " ", ".", "-", "bmw", "4WD", "x5", "1 2", "1.2.3", "--1", "1e", "1e+",
                "1.5L", "1e5L", "0x", "0xG", "08", "01e5", "f")) {
            assertFalse(notNumber, StringUtils.isNumber(notNumber));
        }
    }
}
