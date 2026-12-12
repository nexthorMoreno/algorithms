package org.tpsnexus.algorithm.stralg;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * O(n)
 */
public class PalindromeQueStack {
    private static Stack<Character> stack = new Stack<>();
    private static Queue<Character> queue = new LinkedList<>();

    public static void main(String[] args) {
        String input = "radar";
        boolean isPalindrome = isPalindrome(input);

        System.out.println(input + (isPalindrome ? " is" : " is not") + " a palindrome.");
    }

    private static boolean isPalindrome(String input) {
        char[] charArray = input.toCharArray();

        for (char c : charArray) {
            stack.push(c);
            queue.add(c);
        }

        System.out.println("<STACK>");
        stack.stream().forEach(System.out::println);
        System.out.println("<QUEUE>");
        queue.stream().forEach(System.out::println);

        while (!stack.isEmpty() && !queue.isEmpty()) {
            if (stack.pop() != queue.remove()) {
                return false;
            }
        }

        return true;
    }
}