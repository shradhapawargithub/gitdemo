package Webdriver_practice;

import java.util.LinkedList;
import java.util.Queue;

public class DemoQueue {
	
	public static void main(String[] args) {

        Queue<String> queue = new LinkedList<>();

        // 1️⃣ Add elements
        queue.add("A");
        queue.add("B");
        queue.add("C");
        System.out.println("Queue after adding: " + queue);

        // 2️⃣ Retrieve head (without removing)
        System.out.println("Head Element (peek): " + queue.peek());

        // 3️⃣ Remove elements (FIFO)
        queue.remove(); // removes A
        System.out.println("Queue after remove: " + queue);

        queue.poll(); // removes B
        System.out.println("Queue after poll: " + queue);
    }
}


