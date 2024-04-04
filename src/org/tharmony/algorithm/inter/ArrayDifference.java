package org.tharmony.algorithm.inter;

/**
 * Get rest of the two min and max elements of an array
 * O(n) time complexity
 */
public class ArrayDifference {
    private static final int[] elements = {1,5,2,20,6,7};
    public static int maxDifference;

    public static void main(String[] args) {
        System.out.println(computeDifference(elements));
    }

    public static int computeDifference(int[] elements) {
        int minElement = Integer.MAX_VALUE;
        int maxElement = Integer.MIN_VALUE;

        for(int element : elements) {
            minElement = Math.min(minElement, element);
            maxElement = Math.max(maxElement, element);
        }
        maxDifference = Math.abs(maxElement - minElement);
        return maxDifference;
    }
}
