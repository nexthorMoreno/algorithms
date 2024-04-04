package org.tharmony.algorithm.stralg;

import java.util.Collections;
import java.util.stream.Collectors;

public class Reversal {
    public static void main(String[] args) {
        final String hello = "Hello world";
        char[] charArray = hello.toCharArray();

        for (int i = charArray.length-1; i >= 0; i--) {
            System.out.print(charArray[i]);
        }

        System.out.println("");

        new StringBuilder(new String(charArray))
                .reverse()
                .chars()
                .mapToObj(c -> (char) c)
                .forEach(System.out::print);

        System.out.println();

        String reversed = hello.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.collectingAndThen(Collectors.toList(), list -> {
                    Collections.reverse(list);
                    return String.join("", list);
                }));

        System.out.println(reversed);

    }
}
