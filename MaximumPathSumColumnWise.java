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

        // Initialize first column
        for (int row = 0; row < rowCount; row++) {
            maxSumTable[row][0] = values[row][0];
        }

        for (int col = 1; col < columnCount; col++) {

            long[] largestAndSecondLargest =
                    findLargestAndSecondLargest(maxSumTable, col - 1, rowCount);

            long largestValue = largestAndSecondLargest[0];
            long secondLargestValue = largestAndSecondLargest[1];

            for (int row = 0; row < rowCount; row++) {

                long bestPreviousValue =
                        (maxSumTable[row][col - 1] == largestValue)
                                ? secondLargestValue
                                : largestValue;

                maxSumTable[row][col] =
                        values[row][col] + bestPreviousValue;
            }
        }

        System.out.println(
                findLargestAndSecondLargest(maxSumTable, columnCount - 1, rowCount)[0]
        );
    }

    private static long[] findLargestAndSecondLargest(
            long[][] dpTable,
            int columnIndex,
            int rowCount
    ) {

        long largest = Long.MIN_VALUE;
        long secondLargest = Long.MIN_VALUE;

        for (int row = 0; row < rowCount; row++) {

            if (dpTable[row][columnIndex] > largest) {
                secondLargest = largest;
                largest = dpTable[row][columnIndex];
            } else if (dpTable[row][columnIndex] > secondLargest) {
                secondLargest = dpTable[row][columnIndex];
            }
        }

        return new long[]{largest, secondLargest};
    }
}