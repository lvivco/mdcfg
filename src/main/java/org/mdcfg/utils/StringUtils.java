/**
 *   Copyright (C) 2026 LvivCoffeeCoders team.
 */
package org.mdcfg.utils;

import java.util.regex.Pattern;

public final class StringUtils {
    /**
     * Hex, octal or decimal number with optional type qualifier.
     * Number with leading zero and without decimal point is octal, so {@code 010} is a number but {@code 08} is not.
     */
    private static final Pattern NUMBER_PATTERN = Pattern.compile("[+-]?(?:"
            + "0[xX][0-9a-fA-F]+"
            + "|0[0-7]+"
            + "|(?!0\\d[^.]*$)(?:\\d+[lL]|(?:\\d+\\.?\\d*|\\.\\d+)(?:[eE][+-]?\\d+)?[dDfF]?)"
            + ")");

    private StringUtils() {}

    /** Check whether string is null, empty or contains whitespaces only */
    public static boolean isBlank(String source) {
        return source == null || source.isBlank();
    }

    /** Check whether string contains at least one non whitespace character */
    public static boolean isNotBlank(String source) {
        return !isBlank(source);
    }

    /** Check whether string is a valid Java number */
    public static boolean isNumber(String source) {
        return source != null && NUMBER_PATTERN.matcher(source).matches();
    }
}
