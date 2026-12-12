package org.tpsnexus.algorithm.generics;

import static java.lang.System.out;

/**
 * Example of generic method parameter
 * O(n) time complexity
 */
public class MethodLevelParameter {
    public static void main(String[] args) {
        Integer[] intArray = {2, 4, 6, 8};
        String[] strArray = {"Chiquinquirá", "Saboyá", "Tota", "Maripí"};

        MethodLevelParameter methodLevelParameter = new MethodLevelParameter();

        methodLevelParameter.printArray(intArray);
        methodLevelParameter.printArray(strArray);
    }

    public <T> void printArray(T[] array) {
        for (T element : array) {
            out.print(element + " ");
        }
        out.println();
    }
}