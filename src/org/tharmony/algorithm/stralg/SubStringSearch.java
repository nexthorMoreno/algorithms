package org.tharmony.algorithm.stralg;


public class SubStringSearch {

    public static void main(String[] args) {
        String text = "This is a sample text";
        String pattern = "sample";
        //brute force
        System.out.println(containsSubstring(text, pattern));

        //KMS

    }

    private static boolean containsSubstring(String text, String pattern) {
        String[] words = text.split(" ");

        for (String word : words) {
            if (word.equals(pattern)) {
                return true;
            }
        }
        return false;
    }

}
