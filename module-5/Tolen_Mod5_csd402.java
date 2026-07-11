/*
 * Name: Darreon Tolen
 * Course: CSD402
 * Assignment: Locate Largest and Smallest Array Elements
 *
 * This program finds the row and column locations of the largest
 * and smallest values in two-dimensional int and double arrays.
 */

public class TolenArrayLocations {

    public static void main(String[] args) {

        double[][] doubleArray = {
            {4.5, 2.1, 9.8},
            {7.3, 1.2, 5.6},
            {3.4, 8.9, 6.7}
        };

        int[][] intArray = {
            {12, 5, 18},
            {3, 27, 9},
            {14, 6, 21}
        };

        int[] largestDoubleLocation = locateLargest(doubleArray);
        int[] smallestDoubleLocation = locateSmallest(doubleArray);

        int[] largestIntLocation = locateLargest(intArray);
        int[] smallestIntLocation = locateSmallest(intArray);

        System.out.println("DOUBLE ARRAY RESULTS");
        System.out.println(
            "Largest value is located at row "
            + largestDoubleLocation[0]
            + ", column "
            + largestDoubleLocation[1]
        );

        System.out.println(
            "Smallest value is located at row "
            + smallestDoubleLocation[0]
            + ", column "
            + smallestDoubleLocation[1]
        );

        System.out.println("\nINTEGER ARRAY RESULTS");
        System.out.println(
            "Largest value is located at row "
            + largestIntLocation[0]
            + ", column "
            + largestIntLocation[1]
        );

        System.out.println(
            "Smallest value is located at row "
            + smallestIntLocation[0]
            + ", column "
            + smallestIntLocation[1]
        );
    }

    /**
     * Finds the location of the largest value in a double array.
     *
     * @param arrayParam the two-dimensional double array to search
     * @return an int array containing the row and column location
     */
    public static int[] locateLargest(double[][] arrayParam) {

        validateArray(arrayParam);

        int largestRow = 0;
        int largestColumn = 0;
        double largestValue = arrayParam[0][0];

        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {

                if (arrayParam[row][column] > largestValue) {
                    largestValue = arrayParam[row][column];
                    largestRow = row;
                    largestColumn = column;
                }
            }
        }

        return new int[] {largestRow, largestColumn};
    }

    /**
     * Finds the location of the largest value in an integer array.
     *
     * @param arrayParam the two-dimensional integer array to search
     * @return an int array containing the row and column location
     */
    public static int[] locateLargest(int[][] arrayParam) {

        validateArray(arrayParam);

        int largestRow = 0;
        int largestColumn = 0;
        int largestValue = arrayParam[0][0];

        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {

                if (arrayParam[row][column] > largestValue) {
                    largestValue = arrayParam[row][column];
                    largestRow = row;
                    largestColumn = column;
                }
            }
        }

        return new int[] {largestRow, largestColumn};
    }

    /**
     * Finds the location of the smallest value in a double array.
     *
     * @param arrayParam the two-dimensional double array to search
     * @return an int array containing the row and column location
     */
    public static int[] locateSmallest(double[][] arrayParam) {

        validateArray(arrayParam);

        int smallestRow = 0;
        int smallestColumn = 0;
        double smallestValue = arrayParam[0][0];

        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {

                if (arrayParam[row][column] < smallestValue) {
                    smallestValue = arrayParam[row][column];
                    smallestRow = row;
                    smallestColumn = column;
                }
            }
        }

        return new int[] {smallestRow, smallestColumn};
    }

    /**
     * Finds the location of the smallest value in an integer array.
     *
     * @param arrayParam the two-dimensional integer array to search
     * @return an int array containing the row and column location
     */
    public static int[] locateSmallest(int[][] arrayParam) {

        validateArray(arrayParam);

        int smallestRow = 0;
        int smallestColumn = 0;
        int smallestValue = arrayParam[0][0];

        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {

                if (arrayParam[row][column] < smallestValue) {
                    smallestValue = arrayParam[row][column];
                    smallestRow = row;
                    smallestColumn = column;
                }
            }
        }

        return new int[] {smallestRow, smallestColumn};
    }

    /**
     * Checks that a double array contains values before it is searched.
     *
     * @param arrayParam the array being checked
     */
    private static void validateArray(double[][] arrayParam) {

        if (arrayParam == null
                || arrayParam.length == 0
                || arrayParam[0] == null
                || arrayParam[0].length == 0) {

            throw new IllegalArgumentException(
                "The array must contain at least one value."
            );
        }
    }

    /**
     * Checks that an integer array contains values before it is searched.
     *
     * @param arrayParam the array being checked
     */
    private static void validateArray(int[][] arrayParam) {

        if (arrayParam == null
                || arrayParam.length == 0
                || arrayParam[0] == null
                || arrayParam[0].length == 0) {

            throw new IllegalArgumentException(
                "The array must contain at least one value."
            );
        }
    }
}