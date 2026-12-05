package Collection_Framework.Collection.Queue;
//Part of queue interface
//implementation class of queue
//not thread safe

//In priority queue : //Basic concept of queue is that the
//element present at the top is the highest priority

//Internal working : Priority queue is implemented as a min-heap by default(for natural ordering)
// min-heap - a binary tree in which value of each node is either less
//or equals to its child node

//PriorityQueue is used when we need to process elements based on their priority
//rather than their insertion order (FIFO).

//This means the element with the highest priority is processed first,
// regardless of when it was inserted.

//orders elements based on their natural ordering (For primitives lowest first)
//ex- integers : 1,2,3...    String : a,b, c....

//We can use comparator to give custom ordering

//does not allow null elements



import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueDemo {
    public static void main(String[] args) {

        //By natural ordering
        Queue<Integer> pq = new PriorityQueue<>();
        pq.add(23);
        pq.add(15);
        pq.add(30);
        pq.add(10);
        pq.add(5);
        pq.add(12);

        //here the output will be 5 and not 23 because in priority queue
        //by default the elements get added in their natural ordering
        System.out.println("Printing top element : " +pq.peek());

        System.out.println();
        System.out.println("Queue after adding elements randomly (Undefined order) : "+pq); //not sorted
        //here in output the elements will get sorted in their natural ordering

        System.out.println();
        System.out.println("Removing elements until queue gets empty : " );
        while(!pq.isEmpty()){
            System.out.println( pq.poll());
        }
        System.out.println();



        //FOR CUSTOM ORDERING USE COMPARATOR
        Queue<Integer> pq1 = new PriorityQueue<>(Comparator.reverseOrder());
        pq1.add(23);
        pq1.add(15);
        pq1.add(30);
        pq1.add(10);
        pq1.add(5);
        pq1.add(12);

        System.out.println("Printing top element : " +pq1.peek());

        System.out.println();
        System.out.println("Removing elements until queue gets empty : " );
        while(!pq1.isEmpty()){
            System.out.println( pq1.poll());
        }
    }
}
