package org.tharmony.algorithm.inter;

import java.util.stream.Stream;

public class StringTest {

    public static void main(String[] args) {
        String text = "5hiAFg";
        proceduralWay(text);
        withStreamApi(text);
    }

    private static void proceduralWay(String text) {
        char[] charArray = text.toCharArray();
        int counter = 0;
        String lastThreeChars = text.substring(text.length() - 3, text.length());

        for (int i = 0; i < charArray.length; i++) {
            if (Character.isUpperCase(charArray[i])) {
                counter++;
            }
        }

        if (counter == text.charAt(0)) {
            System.out.println("Valid!");
        } else {
            System.out.println("Not Valid!");
        }
    }


    public static void withStreamApi(String text) {
        long counter = text.chars().filter(Character::isUpperCase).count();
        String lastThreeChars = text.substring(Math.max(0, text.length() - 3));
        char[] charArray = lastThreeChars.toCharArray();

        System.out.println("==> " + reverseCharArray(charArray));

        Stream.of(charArray).forEach(System.out::println);

        if (counter == text.charAt(0)) {
            System.out.println("Valid2!");
        } else {
            System.out.println("Not Valid2!");
        }
    }

    private static String reverseCharArray(char[] charArray) {
        StringBuilder reversedText = new StringBuilder(new String());
        for (int i = charArray.length -1 ; i >= 0; i--) {
            reversedText.append(charArray[i]);
        }
        return reversedText.toString();
    }

}
