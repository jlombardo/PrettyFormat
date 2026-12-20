package net.byteshop.util.string.common;

import java.util.Optional;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for {@link GeneralStringUtils}.
 *
 * @author jlombardo
 */
public class GeneralStringUtilsTest {
    private final String[] goodTestColData = {"xx", "xxx", "x", "xxxxx", "xxxxxxxxx", "xxxx"};

    @Test
    public void testGetLongestLine() {
        assertEquals("xxxxxxxxx", GeneralStringUtils.getLongestLine(goodTestColData));
    }

    @Test
    public void testGetLongestLineSingleElement() {
        assertEquals("only", GeneralStringUtils.getLongestLine(new String[]{"only"}));
    }

    @Test
    public void testGetLongestLineTieReturnsFirst() {
        assertEquals("aaa", GeneralStringUtils.getLongestLine(new String[]{"aaa", "bbb", "cc"}));
    }

    @Test
    public void testGetLongestLineEmptyStrings() {
        assertEquals("", GeneralStringUtils.getLongestLine(new String[]{"", ""}));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetLongestLineEmptyArrayThrows() {
        GeneralStringUtils.getLongestLine(new String[0]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetLongestLineNullArrayThrows() {
        GeneralStringUtils.getLongestLine(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetLongestLineNullElementThrows() {
        GeneralStringUtils.getLongestLine(new String[]{"a", null, "bb"});
    }

    @Test
    public void testGetLongestLine2Present() {
        Optional<String> result = GeneralStringUtils.getLongestLine2(goodTestColData);
        assertTrue(result.isPresent());
        assertEquals("xxxxxxxxx", result.get());
    }

    @Test
    public void testGetLongestLine2SingleElement() {
        assertEquals(Optional.of("only"), GeneralStringUtils.getLongestLine2(new String[]{"only"}));
    }

    @Test
    public void testGetLongestLine2TieReturnsFirst() {
        assertEquals(Optional.of("first"), GeneralStringUtils.getLongestLine2(new String[]{"first", "12345"}));
    }

    @Test
    public void testGetLongestLine2EmptyArray() {
        assertFalse(GeneralStringUtils.getLongestLine2(new String[0]).isPresent());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetLongestLine2NullArrayThrows() {
        GeneralStringUtils.getLongestLine2(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testGetLongestLine2NullElementThrows() {
        GeneralStringUtils.getLongestLine2(new String[]{"a", null});
    }

    @Test
    public void testPadLeft() {
        assertEquals("   42", GeneralStringUtils.padLeft("42", " ", 3));
        assertEquals("000xx", GeneralStringUtils.padLeft("xx", "0", 3));
        assertEquals("ababx", GeneralStringUtils.padLeft("x", "ab", 2));
    }

    @Test
    public void testPadLeftZeroPads() {
        assertEquals("xx", GeneralStringUtils.padLeft("xx", " ", 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadLeftNegativePadsThrows() {
        GeneralStringUtils.padLeft("xx", " ", -3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadLeftNullStringThrows() {
        GeneralStringUtils.padLeft(null, " ", 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadLeftNullPadCharThrows() {
        GeneralStringUtils.padLeft("xx", null, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadLeftEmptyPadCharThrows() {
        GeneralStringUtils.padLeft("xx", "", 2);
    }

    @Test
    public void testPadLeftEmptyString() {
        assertEquals("----", GeneralStringUtils.padLeft("", "-", 4));
    }

    @Test
    public void testPadRight() {
        assertEquals("42   ", GeneralStringUtils.padRight("42", " ", 3));
        assertEquals("xx000", GeneralStringUtils.padRight("xx", "0", 3));
        assertEquals("xabab", GeneralStringUtils.padRight("x", "ab", 2));
    }

    @Test
    public void testPadRightZeroPads() {
        assertEquals("xx", GeneralStringUtils.padRight("xx", " ", 0));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadRightNegativePadsThrows() {
        GeneralStringUtils.padRight("xx", " ", -3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadRightNullStringThrows() {
        GeneralStringUtils.padRight(null, " ", 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadRightNullPadCharThrows() {
        GeneralStringUtils.padRight("xx", null, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPadRightEmptyPadCharThrows() {
        GeneralStringUtils.padRight("xx", "", 2);
    }

    @Test
    public void testPadRightEmptyString() {
        assertEquals("----", GeneralStringUtils.padRight("", "-", 4));
    }
}
