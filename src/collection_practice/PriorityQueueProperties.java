package collection_practice;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueProperties {
	
public static void main(String[] args) {
        
        // Creating a PriorityQueue(smallest element has highest priority)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // Inserting elements
        pq.add(50);
        pq.add(20);
        pq.add(40);
        pq.add(10);
        pq.add(30);

        System.out.println("Priority Queue elements: " + pq);
        
        Iterator<Integer> iter = pq.iterator();
        while(iter.hasNext())
        {
        	System.out.println(iter.next());
        }

        // Retrieval - 
        System.out.println("Peek element (highest priority): " + pq.peek());

        // Deleting elements based on priority
        System.out.println("Polling elements (removing in priority order):" + pq.poll());
        
        
       while (!pq.isEmpty()) 
       {
           System.out.println("Removed: " + pq.poll() + " | Current Queue: " + pq);
        }
    }
}