package org.tharmony.algorithm.miscellaneous;

public class NumbersPyramid {
    public static void main(String[] args) {
        int[] numbers = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int counter = 1;
        int rowCount = 0;

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            rowCount++;

            if (counter == rowCount) {
                System.out.println();
                counter++;
                rowCount = 0;

            }
        }

    }

}
