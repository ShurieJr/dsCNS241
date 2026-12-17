package Queues;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

public class QueueAPI {
    static void main() {
        Queue<String> names = new LinkedList<>();
//        names.add("Ali");
//        names.add("Gedi");
//        names.offer("Hawa");
//
//        System.out.println("Names: " + names);
//        System.out.println("first: " + names.element());
//        System.out.println("first: " + names.peek());

        System.out.println(names.poll());  //null
        try {
            names.remove();  //exception
        } catch (NoSuchElementException e) {
            System.out.println("The queue is Empty!");
        }

    }
}
