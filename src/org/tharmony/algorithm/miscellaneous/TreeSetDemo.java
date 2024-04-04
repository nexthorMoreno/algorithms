package org.tharmony.algorithm.miscellaneous;

import jdk.jshell.execution.Util;
import org.tharmony.algorithm.utils.Utils;

import java.util.Set;
import java.util.TreeSet;
import java.util.Collections;

/**
 * Stores unique elements
 * Doesn't have order
 * Sort asc
 * not thread safe
 * Doesn't accept nulls
 * Doesn't accept duplicates
 * Add / remove takes O(log n) time
 * print take o(n)
 */
public class TreeSetDemo {
    public static void main(String[] args) {
        Set<String> treeSet = new TreeSet();
        Set syncSet = Collections.synchronizedSet(treeSet);

        treeSet.add("A");
        treeSet.add("B");
        treeSet.add("C");
        treeSet.add("D");
        treeSet.add("D");

        if(syncSet != null) {
            System.out.println("yes!!");
        }
        System.out.println("Synchronized: " + syncSet.toString());

        Utils.println("" + treeSet);

        Utils.println("" + treeSet.contains("A"));

        treeSet.remove("B");

        Utils.println("" + treeSet);








    }

}
