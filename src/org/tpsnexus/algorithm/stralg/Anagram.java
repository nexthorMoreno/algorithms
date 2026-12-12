package org.tpsnexus.algorithm.stralg;

import java.util.HashMap;
import java.util.Map;

public class Anagram {

    public static void main(String[] args) {
        String word = "LISTEN";
        String word2 = "SILENT";

        System.out.println(isAmagram(word, word2));
    }

    public static boolean isAmagram(String word, String word2) {
        Map<String, String> map = new HashMap<>();
        char[] charArray = word.toCharArray();
        char[] charArray2 = word2.toCharArray();

        if(baseCases(word, word2)) {
            return true;
        }

        for (int i = 0; i < charArray.length; i++) {
            for (int j = 0; j < charArray2.length; j++) {
                if(charArray[i] == charArray[j]) {
                    map.put(""+i , charArray[i]+"");
                }
            }

        }

        return (map.size() == word.length());
    }

    public static boolean baseCases(String word, String word2) {
        if(word.equalsIgnoreCase(word2)) {
            return true;
        } else if(word.length() != word2.length()) {
            return false;
        }
        return false;
    }


}
