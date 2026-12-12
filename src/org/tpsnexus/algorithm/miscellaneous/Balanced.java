package org.tpsnexus.algorithm.miscellaneous;

/**
 * Time Complexity: O(NLogN)
 * Auxiliary space: O(1).
 */
public class Balanced {
    public static void main(String[] args) {
        String p = "{[()]}";
        System.out.println(isBalanced(p));
    }

    public static boolean isBalanced(String str) {
        if (null == str || ((str.length() % 2) != 0)) {
            return false;
        } else {
            char[] ch = str.toCharArray();
            for (char c : ch) {
                if (!(c == '{' || c == '[' || c == '(' || c == '}' || c == ']' || c == ')')) {
                    return false;
                }
            }
        }

        while (str.contains("()") || str.contains("[]") || str.contains("{}")) {
            str = str.replaceAll("\\(\\)", "")
                    .replaceAll("\\[\\]", "")
                    .replaceAll("\\{\\}", "");
        }
        return (str.length() == 0);
    }


}
