package Webdriver_practice;

import java.util.PriorityQueue;

public class ProgramOfPriorityQueue {
	public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Addition
        pq.add(30);
        pq.add(10);
        pq.add(20);

        System.out.println("Priority Queue: " + pq);

        // Retrieval
        System.out.println("Peek Element (Highest Priority): " + pq.peek());

        // Deletion
        System.out.println("Removed Element: " + pq.poll());
        System.out.println("After Removal: " + pq);
    }

}
