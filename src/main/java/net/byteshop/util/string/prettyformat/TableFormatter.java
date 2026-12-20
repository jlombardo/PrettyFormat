package net.byteshop.util.string.prettyformat;

import java.util.StringJoiner;
import net.byteshop.util.string.common.GeneralStringUtils;

/**
 * This class is a utility for outputting nicely formatted tabular String data
 * where mono-spaced fonts are used such as at the console and with some GUI
 * components.<br>
 * <br>
 * It primarily solves the problem of proper column justification where row
 * length and justification needs vary. This class is stateless and does not
 * mutate caller-provided input arrays.
 *
 * @author Jim Lombardo, jlombardo@byteshop.net
 * @version 1.02
 * @since JDK 8
 */
public class TableFormatter {
    private static final int FIRST_ROW = 0;

    /**
     * Formats mono-spaced output table with properly justified and spaced columns.
     * This is typically needed for console output but can be used anywhere a
     * mono-spaced table of data can be displayed.<br>
     * <br>
     * Example Input:
     * <pre>
     * String[][] goodTestData1 = {
     *      {"Part No","Description","Qty","Unit Cost","Ext. Price"},
     *      {"-------","-----------","---","---------","----------"},
     *      {"A100","Brewer Hat","2","29.95","59.90"},
     *      {"B12345","Mosquito Sprayer","20","9.95","199.99"}
     *  };
     *
     * JustifyDirection[] goodPads = {
     *      JustifyDirection.LEFT,JustifyDirection.LEFT,
     *      JustifyDirection.RIGHT,JustifyDirection.RIGHT,
     *      JustifyDirection.RIGHT
     *  };
     *
     * int spacers = 2;
     *
     * Example Output:
     *
     * Part No  Description       Qty  Unit Cost  Ext. Price
     * -------  -----------       ---  ---------  ----------
     * A100     Brewer Hat          2      29.95       59.90
     * B12345   Mosquito Sprayer   20       9.95      199.99
     * </pre>
     *
     * @param data a rectangular 2D array of non-null row/column data
     * @param justifyDir a 1D array of non-null {@link JustifyDirection} options
     * for each column in order from left to right relative to the input data
     * @param spacers non-negative number of spaces to use between columns
     * @return table formatted as one large String with each row terminated by {@code '\n'}
     * @throws IllegalArgumentException when input is null or empty, contains
     * null rows/cells/justification entries, is jagged, has negative spacers,
     * or when {@code justifyDir} length doesn't match the column count
     * @since JDK 8
     */
    public String toFormattedStr(String[][] data,
            JustifyDirection[] justifyDir, int spacers) {

        validateTableInput(data, justifyDir, spacers);

        int cols = data[FIRST_ROW].length;
        String[][] formatted = justifyColumns(cols, data, justifyDir);
        String spacing = buildSpacing(spacers);

        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < formatted.length; row++) {
            StringJoiner sj = new StringJoiner(spacing);
            for (int col = 0; col < cols; col++) {
                sj.add(formatted[row][col]);
            }
            sb.append(sj.toString()).append('\n');
        }

        return sb.toString();
    }

    private void validateTableInput(String[][] data,
            JustifyDirection[] justifyDir, int spacers) {
        if (data == null || justifyDir == null || data.length == 0
                || justifyDir.length == 0) {
            throw new IllegalArgumentException(
                    "Input arguments cannot be null or empty");
        }
        if (spacers < 0) {
            throw new IllegalArgumentException(
                    "Spacers cannot be negative");
        }
        if (data[FIRST_ROW] == null || data[FIRST_ROW].length == 0) {
            throw new IllegalArgumentException(
                    "Rows cannot be null or empty");
        }

        int cols = data[FIRST_ROW].length;
        if (cols != justifyDir.length) {
            throw new IllegalArgumentException(
                    "JustifyDirection options don't match column count");
        }
        for (int col = 0; col < justifyDir.length; col++) {
            if (justifyDir[col] == null) {
                throw new IllegalArgumentException(
                        "JustifyDirection entries cannot be null");
            }
        }
        for (int row = 0; row < data.length; row++) {
            if (data[row] == null || data[row].length != cols) {
                throw new IllegalArgumentException(
                        "All rows must be non-null and have the same column count");
            }
            for (int col = 0; col < cols; col++) {
                if (data[row][col] == null) {
                    throw new IllegalArgumentException(
                            "Cell values cannot be null");
                }
            }
        }
    }

    private String buildSpacing(int spacers) {
        StringBuilder sb = new StringBuilder(spacers);
        for (int i = 0; i < spacers; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private String[][] justifyColumns(int cols, String[][] data, JustifyDirection[] justifyDir) {
        String[][] formatted = new String[data.length][cols];

        for (int colNo = 0; colNo < cols; colNo++) {
            String[] colData = new String[data.length];
            for (int row = 0; row < data.length; row++) {
                colData[row] = data[row][colNo];
            }

            if (justifyDir[colNo] == JustifyDirection.LEFT) {
                colData = leftJustifyData(colData);
            } else {
                colData = rightJustifyData(colData);
            }

            for (int row = 0; row < data.length; row++) {
                formatted[row][colNo] = colData[row];
            }
        }

        return formatted;
    }

    /**
     * Left justifies a column of data across rows using trailing space padding.
     * The input array is not modified.
     *
     * @param data a non-null, non-empty array of non-null cell values for one column
     * @return a new array containing the left-justified column values
     * @throws IllegalArgumentException if {@code data} is null, empty, or contains null elements
     */
    public String[] leftJustifyData(String[] data) {
        String longestLine = GeneralStringUtils.getLongestLine(data);
        String[] justified = new String[data.length];

        for (int i = 0; i < data.length; i++) {
            int pads = longestLine.length() - data[i].length();
            justified[i] = pads > 0
                    ? GeneralStringUtils.padRight(data[i], " ", pads)
                    : data[i];
        }

        return justified;
    }

    /**
     * Right justifies a column of data across rows using leading space padding.
     * The input array is not modified.
     *
     * @param data a non-null, non-empty array of non-null cell values for one column
     * @return a new array containing the right-justified column values
     * @throws IllegalArgumentException if {@code data} is null, empty, or contains null elements
     */
    public String[] rightJustifyData(String[] data) {
        String longestLine = GeneralStringUtils.getLongestLine(data);
        String[] justified = new String[data.length];

        for (int i = 0; i < data.length; i++) {
            int pads = longestLine.length() - data[i].length();
            justified[i] = pads > 0
                    ? GeneralStringUtils.padLeft(data[i], " ", pads)
                    : data[i];
        }

        return justified;
    }
}
