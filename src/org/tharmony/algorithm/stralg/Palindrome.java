package org.tharmony.algorithm.stralg;

/**
 * Complexity: O(n)
 */
public class Palindrome {

    public static void main(String[] args) {
        String text = "radar";
        char[] arr = text.toCharArray();
        StringBuilder b = new StringBuilder();

        for (int i = arr.length - 1; arr.length > i && i >= 0; i--) {
            b.append(arr[i]);
        }

        System.out.println(((b.toString().equals(text)) ? "yes" : "No"));
    }

}
