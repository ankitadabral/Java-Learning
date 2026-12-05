package Collection_Framework.Collection.Queue;

import java.util.LinkedList;
import java.util.Queue;
//Queue is an interface
//Queue is data structure based on FIFO principle (First in first out)
//Elements are added in the last end and removed from first end
//not thread safe
public class QueueDemo_WithLinkedList {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(5); //enqueue
        queue.add(2); // add from the last of queue
        queue.add(7); // throws illegal state exception if element does not get added in the queue
        queue.add(4);

        queue.offer(1); //add element from the last end of the queue
        // but it does not throw exception if element does not get added in the queue


        System.out.println("Initial Queue : "+ queue);

        Integer i = queue.remove(); //dequeue - remove from first end of the queue
        //throws exception if queue is empty
        System.out.println();
        System.out.println("Removed element : "+ i);
        System.out.println();
        System.out.println("Printing queue after removing one element :" + queue);

        Integer a = queue.peek(); //peek - returns the head or top of queue
        queue.element(); // returns the head or top of queue
        //The only difference between peek and element is that if the queue is empty
        //then peek returns null and element throws exception
        System.out.println();
        System.out.println("Element present at top of queue : "+a);


        Integer b = queue.poll(); // returns and removes the head or top element of the queue
        //returns null if queue is empty
        System.out.println();
        System.out.println("Returning and removing head of the queue : "+ b);
        System.out.println();
        System.out.println("Printing queue after removing head or top element: "+ queue);

    }
}
