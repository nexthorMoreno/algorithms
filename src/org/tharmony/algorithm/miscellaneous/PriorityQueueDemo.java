package org.tharmony.algorithm.miscellaneous;

import org.tharmony.algorithm.utils.Utils;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * FIFO structure. Server high priorities at first
 */
public class PriorityQueueDemo {

    public static void main(String[] args) {
        getWithNaturalOrderAndLetters();
        getWithReverseOrderAndNumbers();
    }

    private static void getWithNaturalOrderAndLetters() {
        Queue<String> queue1 = new PriorityQueue<>();

        queue1.offer("A");
        queue1.offer("D");
        queue1.offer("Z");
        queue1.offer("D");
        queue1.offer("B");
        queue1.offer("F");

        //removes one by one
        while(!queue1.isEmpty()) {
            Utils.println(queue1.poll());
        }
    }

    private static void getWithReverseOrderAndNumbers() {
        Queue<Double> queue = new PriorityQueue<>(Collections.reverseOrder());
        queue.offer(5.0);
        queue.offer(3.0);
        queue.offer(4.0);
        queue.offer(1.0);
        queue.offer(2.0);

        //removes one by one
        while (!queue.isEmpty()) {
            Utils.println(String.valueOf(queue.poll()));
        }
    }
}
