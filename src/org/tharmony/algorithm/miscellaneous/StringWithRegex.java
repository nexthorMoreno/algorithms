package org.tharmony.algorithm.miscellaneous;

import java.util.Arrays;

public class StringWithRegex {

    public static final String EMPTY_SPACE = " ";

    public static void main(String[] args) {
        String s = "He is a very good day, isn't he?";

        s = s.trim();
        s = s.replaceAll("[ !,?._'@]+", " ");
        String[] arr = s.isEmpty() ? new String[0] : s.split(EMPTY_SPACE);
        System.out.println(arr.length);
        Arrays.stream(arr).forEach(System.out::println);

    }

}
