package org.tharmony.algorithm.miscellaneous;

import org.tharmony.algorithm.utils.Utils;

import java.util.LinkedList;
import java.util.Queue;

/**
 * this is FIFO
 * enqueue == add == offer()
 * dequeue == remove == poll()
 */
public class QueueDemo {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.add("Chiquinquirá");
        queue.offer("Boyacá");
        Utils.println(queue.toString());

        //removes the head of this queue
        Utils.println(queue.poll() + " Has been removed");

        Utils.println(queue.toString());

        queue.offer("Muzo");

        //show the head of this Queue
        Utils.println(queue.element());

        //show the head of this Queue
        Utils.println(queue.peek());
    }

}
