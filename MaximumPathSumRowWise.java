import java.util.*;

public class MaximumPathSum {

    public static void main(String[] args) {

        int rowCount, columnCount;
        long[][] values;

        try (Scanner scanner = new Scanner(System.in)) {

            rowCount = scanner.nextInt();
            columnCount = scanner.nextInt();

            values = new long[rowCount][columnCount];

            for (int row = 0; row < rowCount; row++) {
                for (int col = 0; col < columnCount; col++) {
                    values[row][col] = scanner.nextLong();
                }
            }
        }

        long[][] maxSumTable = new long[rowCount][columnCount];

        System.arraycopy(values[0], 0, maxSumTable[0], 0, columnCount);

        for (int row = 1; row < rowCount; row++) {

            long[] largestAndSecondLargest =
                    findLargestAndSecondLargest(maxSumTable, row - 1, columnCount);

            long largestValue = largestAndSecondLargest[0];
            long secondLargestValue = largestAndSecondLargest[1];

            for (int col = 0; col < columnCount; col++) {

                long bestPreviousValue =
                        (maxSumTable[row - 1][col] == largestValue)
                                ? secondLargestValue
                                : largestValue;

                maxSumTable[row][col] = values[row][col] + bestPreviousValue;
            }
        }

        System.out.println(
                findLargestAndSecondLargest(maxSumTable, rowCount - 1, columnCount)[0]
        );
    }

    private static long[] findLargestAndSecondLargest(
            long[][] dpTable,
            int rowIndex,
            int columnCount
    ) {

        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;

        for (int col = 0; col < columnCount; col++) {

            if (dpTable[rowIndex][col] > largest) {
                secondLargest = largest;
                largest = dpTable[rowIndex][col];
            } else if (dpTable[rowIndex][col] > secondLargest) {
                secondLargest = dpTable[rowIndex][col];
            }
        }

        return new long[]{largest, secondLargest};
    }
}