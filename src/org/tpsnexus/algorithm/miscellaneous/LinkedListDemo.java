package org.tpsnexus.algorithm.miscellaneous;

import org.tpsnexus.algorithm.utils.Utils;

import java.util.LinkedList;

/**
 * Dynamic data structure
 * Not ordered, can be ordered using Natural order
 * Insert and delete in O(1)
 * Serach and access in O(n)
 * Implement in playlist and GPS's
 *  LinkedList is not inherently LIFO (Last In, First Out). Instead, it is a doubly-linked list data structure,
 *  meaning each element in the list is connected to both the previous and next elements.
 *
 * However, you can implement LIFO behavior using a LinkedList by utilizing the addFirst()
 * and removeFirst() methods to add and remove elements from the beginning of the list.
 * This effectively turns the LinkedList into a stack, where the most recently added element is the first to be removed.
 *
 */
public class LinkedListDemo {

    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.offer("A");
        linkedList.push("B");
        linkedList.offer("C");
        linkedList.push("D");
        linkedList.offer("E");
        Utils.println("Poped " + linkedList.pop());

        linkedList.add(2, "S");

        Utils.println(String.valueOf(linkedList));

        Utils.println("First: " + linkedList.peekFirst());
        Utils.println("Last: " + linkedList.peekLast());

        linkedList.removeFirst();
        linkedList.removeLast();

        //First element
        Utils.println(linkedList.peek());

    }

}
