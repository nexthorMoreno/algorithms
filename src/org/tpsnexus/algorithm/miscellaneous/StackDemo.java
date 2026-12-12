package org.tpsnexus.algorithm.miscellaneous;

import java.util.Stack;

/**
 * This is LIFO
 * Commonly used for redo undo
 */

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.add("Colombia");
        stack.add("Chiquinquirá");
        stack.add("Boyacá");
        stack.add("Maripi");
        stack.add("Maripi");

        print(stack);

        String hey = stack.pop();
        System.out.println("Removed: " + hey);

        System.out.println();

        print(stack);

        stack.push("Muzo");

        System.out.println();

        print(stack);

        System.out.println("Found Chiquinquirá: "  + (stack.search("Chiquinquirá") == 4) );;


    }

    private static void print(Stack<String> text) {
        text.forEach(System.out::println);
    }
}
