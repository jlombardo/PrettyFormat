package net.byteshop.util.string.prettyformat;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for {@link TableFormatter}.
 *
 * @author Jim Lombardo, jlombardo@byteshop.net
 * @version 1.02
 * @since JDK 8
 */
public class TableFormatterTest {
    private TableFormatter formatter;

    private String[][] goodTestData1;
    private JustifyDirection[] goodPads;
    private String[] goodTestColData;

    @Before
    public void setUp() {
        formatter = new TableFormatter();
        goodTestData1 = new String[][]{
            {"Part No", "Description", "Qty", "Unit Cost", "Ext. Price"},
            {"-------", "-----------", "---", "---------", "----------"},
            {"A100", "Brewer Hat", "2", "29.95", "59.90"},
            {"B12345", "Mosquito Sprayer", "20", "9.95", "199.99"}
        };
        goodPads = new JustifyDirection[]{
            JustifyDirection.LEFT, JustifyDirection.LEFT,
            JustifyDirection.RIGHT, JustifyDirection.RIGHT,
            JustifyDirection.RIGHT
        };
        goodTestColData = new String[]{"xx", "xxx", "x", "xxxxx", "xxxxxxxxx", "xxxx"};
    }

    @Test
    public void testToFormattedStrMixedJustification() {
        String expected =
                "Part No  Description       Qty  Unit Cost  Ext. Price\n" +
                "-------  -----------       ---  ---------  ----------\n" +
                "A100     Brewer Hat          2      29.95       59.90\n" +
                "B12345   Mosquito Sprayer   20       9.95      199.99\n";

        String actual = formatter.toFormattedStr(goodTestData1, goodPads, 2);
        assertEquals(expected, actual);
    }

    @Test
    public void testToFormattedStrAllLeftJustified() {
        String[][] data = {
            {"A", "BC"},
            {"DEF", "G"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.LEFT};

        String expected =
                "A    BC\n" +
                "DEF  G \n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 2));
    }

    @Test
    public void testToFormattedStrAllRightJustified() {
        String[][] data = {
            {"A", "BC"},
            {"DEF", "G"}
        };
        JustifyDirection[] pads = {JustifyDirection.RIGHT, JustifyDirection.RIGHT};

        String expected =
                "  A  BC\n" +
                "DEF   G\n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 2));
    }

    @Test
    public void testToFormattedStrZeroSpacers() {
        String[][] data = {
            {"A", "B"},
            {"CC", "DD"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};

        String expected =
                "A  B\n" +
                "CCDD\n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 0));
    }

    @Test
    public void testToFormattedStrCustomSpacers() {
        String[][] data = {
            {"A", "B"},
            {"CC", "D"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};

        String expected =
                "A     B\n" +
                "CC    D\n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 4));
    }

    @Test
    public void testToFormattedStrSingleColumn() {
        String[][] data = {
            {"a"},
            {"bbb"},
            {"cc"}
        };
        JustifyDirection[] pads = {JustifyDirection.RIGHT};

        String expected =
                "  a\n" +
                "bbb\n" +
                " cc\n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 2));
    }

    @Test
    public void testToFormattedStrEqualWidthsNoPaddingNeeded() {
        String[][] data = {
            {"AB", "CD"},
            {"EF", "GH"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};

        String expected =
                "AB CD\n" +
                "EF GH\n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 1));
    }

    @Test
    public void testToFormattedStrSingleRow() {
        String[][] data = {{"Part No", "Qty", "Price"}};
        JustifyDirection[] pads = {
            JustifyDirection.LEFT, JustifyDirection.RIGHT, JustifyDirection.RIGHT
        };

        assertEquals("Part No  Qty  Price\n", formatter.toFormattedStr(data, pads, 2));
    }

    @Test
    public void testToFormattedStrDoesNotMutateInput() {
        String[][] data = {
            {"A", "BC"},
            {"DEF", "G"}
        };
        String[][] snapshot = {
            {"A", "BC"},
            {"DEF", "G"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};

        formatter.toFormattedStr(data, pads, 2);

        assertArrayEquals(snapshot[0], data[0]);
        assertArrayEquals(snapshot[1], data[1]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNegativeSpacers() {
        formatter.toFormattedStr(goodTestData1, goodPads, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNullRow() {
        String[][] data = {
            {"A", "B"},
            null
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrEmptyFirstRow() {
        String[][] data = {{}};
        JustifyDirection[] pads = {JustifyDirection.LEFT};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrJaggedRows() {
        String[][] data = {
            {"A", "B", "C"},
            {"D", "E"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrJaggedLaterRow() {
        String[][] data = {
            {"A", "B"},
            {"D", "E", "F"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNullCell() {
        String[][] data = {
            {"A", "B"},
            {null, "D"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNullJustifyDirectionElement() {
        String[][] data = {
            {"A", "B"},
            {"C", "D"}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, null};
        formatter.toFormattedStr(data, pads, 2);
    }

    @Test
    public void testToFormattedStrWithEmptyCells() {
        String[][] data = {
            {"", "Value"},
            {"ID", ""}
        };
        JustifyDirection[] pads = {JustifyDirection.LEFT, JustifyDirection.RIGHT};

        String expected =
                "   Value\n" +
                "ID      \n";

        assertEquals(expected, formatter.toFormattedStr(data, pads, 1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNullTestData() {
        formatter.toFormattedStr(null, goodPads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrNullPads() {
        formatter.toFormattedStr(goodTestData1, null, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrEmptyData() {
        formatter.toFormattedStr(new String[0][0], goodPads, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrEmptyPads() {
        formatter.toFormattedStr(goodTestData1, new JustifyDirection[0], 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrMismatchedPadsTooFew() {
        JustifyDirection[] tooFew = {JustifyDirection.LEFT, JustifyDirection.RIGHT};
        formatter.toFormattedStr(goodTestData1, tooFew, 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testToFormattedStrMismatchedPadsTooMany() {
        String[][] data = {
            {"A", "B"},
            {"C", "D"}
        };
        JustifyDirection[] tooMany = {
            JustifyDirection.LEFT, JustifyDirection.LEFT, JustifyDirection.RIGHT
        };
        formatter.toFormattedStr(data, tooMany, 2);
    }

    @Test
    public void testRightJustifyData() {
        String[] expected = {
            "       xx",
            "      xxx",
            "        x",
            "    xxxxx",
            "xxxxxxxxx",
            "     xxxx"
        };
        assertArrayEquals(expected, formatter.rightJustifyData(goodTestColData));
    }

    @Test
    public void testRightJustifyDataSingleElement() {
        String[] input = {"only"};
        assertArrayEquals(new String[]{"only"}, formatter.rightJustifyData(input));
    }

    @Test
    public void testRightJustifyDataEqualLengths() {
        String[] input = {"aa", "bb", "cc"};
        assertArrayEquals(new String[]{"aa", "bb", "cc"}, formatter.rightJustifyData(input));
    }

    @Test
    public void testRightJustifyDataWithEmptyString() {
        String[] input = {"", "abc"};
        assertArrayEquals(new String[]{"   ", "abc"}, formatter.rightJustifyData(input));
    }

    @Test
    public void testLeftJustifyData() {
        String[] expected = {
            "xx       ",
            "xxx      ",
            "x        ",
            "xxxxx    ",
            "xxxxxxxxx",
            "xxxx     "
        };
        assertArrayEquals(expected, formatter.leftJustifyData(goodTestColData));
    }

    @Test
    public void testLeftJustifyDataSingleElement() {
        String[] input = {"only"};
        assertArrayEquals(new String[]{"only"}, formatter.leftJustifyData(input));
    }

    @Test
    public void testLeftJustifyDataEqualLengths() {
        String[] input = {"aa", "bb", "cc"};
        assertArrayEquals(new String[]{"aa", "bb", "cc"}, formatter.leftJustifyData(input));
    }

    @Test
    public void testLeftJustifyDataWithEmptyString() {
        String[] input = {"", "abc"};
        assertArrayEquals(new String[]{"   ", "abc"}, formatter.leftJustifyData(input));
    }

    @Test
    public void testRightJustifyDataDoesNotMutateInput() {
        String[] input = {"a", "bbb", "cc"};
        String[] snapshot = input.clone();
        formatter.rightJustifyData(input);
        assertArrayEquals(snapshot, input);
    }

    @Test
    public void testLeftJustifyDataDoesNotMutateInput() {
        String[] input = {"a", "bbb", "cc"};
        String[] snapshot = input.clone();
        formatter.leftJustifyData(input);
        assertArrayEquals(snapshot, input);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRightJustifyDataNullThrows() {
        formatter.rightJustifyData(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRightJustifyDataEmptyThrows() {
        formatter.rightJustifyData(new String[0]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testRightJustifyDataNullElementThrows() {
        formatter.rightJustifyData(new String[]{"a", null});
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLeftJustifyDataNullThrows() {
        formatter.leftJustifyData(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLeftJustifyDataEmptyThrows() {
        formatter.leftJustifyData(new String[0]);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testLeftJustifyDataNullElementThrows() {
        formatter.leftJustifyData(new String[]{"a", null});
    }
}
