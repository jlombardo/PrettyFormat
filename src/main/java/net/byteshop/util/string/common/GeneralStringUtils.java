package net.byteshop.util.string.common;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

/**
 * Basic text handling utilities.
 *
 * @author Jim Lombardo, jlombardo@byteshop.net
 * @version 1.02
 * @since JDK 8
 */
public final class GeneralStringUtils {

    private GeneralStringUtils() {
        // Utility class; prevent instantiation.
    }

    /**
     * Gets the longest line in a collection of lines (rows).
     *
     * @param data a non-null, non-empty 1-D array of non-null lines (rows)
     * @return the longest line (row); if tied, the first longest line is returned
     * @throws IllegalArgumentException if {@code data} is null, empty, or contains null elements
     */
    public static String getLongestLine(final String[] data) {
        return getLongestLine2(data)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Input array cannot be null or empty"));
    }

    /**
     * Gets the longest line in a collection of lines (rows).
     *
     * @param data a non-null 1-D array of non-null lines (rows)
     * @return an {@link Optional} containing the longest line (row), or empty if {@code data} is empty
     * @throws IllegalArgumentException if {@code data} is null or contains null elements
     */
    public static Optional<String> getLongestLine2(final String[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }
        for (String line : data) {
            if (line == null) {
                throw new IllegalArgumentException("Input array elements cannot be null");
            }
        }
        return Arrays.stream(data)
                .max(Comparator.comparingInt(String::length));
    }

    /**
     * Pads a String by adding padding text to the left.
     *
     * @param str the non-null String to pad
     * @param padChar the non-null, non-empty String to repeat as padding
     * @param padsToAdd the non-negative number of times to prepend {@code padChar}
     * @return the left-padded String
     * @throws IllegalArgumentException if {@code str} is null, {@code padChar} is null or empty,
     * or {@code padsToAdd} is negative
     */
    public static String padLeft(final String str, final String padChar, final int padsToAdd) {
        validatePadInputs(str, padChar, padsToAdd);
        StringBuilder sb = new StringBuilder(str.length() + (padChar.length() * padsToAdd));
        for (int i = 0; i < padsToAdd; i++) {
            sb.append(padChar);
        }
        return sb.append(str).toString();
    }

    /**
     * Pads a String by adding padding text to the right.
     *
     * @param str the non-null String to pad
     * @param padChar the non-null, non-empty String to repeat as padding
     * @param padsToAdd the non-negative number of times to append {@code padChar}
     * @return the right-padded String
     * @throws IllegalArgumentException if {@code str} is null, {@code padChar} is null or empty,
     * or {@code padsToAdd} is negative
     */
    public static String padRight(final String str, final String padChar, final int padsToAdd) {
        validatePadInputs(str, padChar, padsToAdd);
        StringBuilder sb = new StringBuilder(str.length() + (padChar.length() * padsToAdd));
        sb.append(str);
        for (int i = 0; i < padsToAdd; i++) {
            sb.append(padChar);
        }
        return sb.toString();
    }

    private static void validatePadInputs(final String str, final String padChar, final int padsToAdd) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        if (padChar == null || padChar.isEmpty()) {
            throw new IllegalArgumentException("Pad string cannot be null or empty");
        }
        if (padsToAdd < 0) {
            throw new IllegalArgumentException("Number of pads cannot be negative");
        }
    }
}
