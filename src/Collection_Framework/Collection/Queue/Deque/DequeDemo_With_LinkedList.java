package Collection_Framework.Collection.Queue.Deque;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo_With_LinkedList {
    public static void main(String[] args) {

        //not thread safe
        //Uses internally doubly linked list
        //Extra memory for node references(each node consist of data value
        // previous node pointer and next node pointer)
        //null elements are allowed

        // Use it only when we want to insert or delete elements from middle of the queue

        Deque<Integer> deque1 = new LinkedList<>();
        deque1.addFirst(10);
        deque1.addLast(20);
        deque1.offerFirst(5);
        deque1.offerLast(25);
        // 5, 10, 20, 25
        System.out.println("Initial Deque 1 : "+deque1);

        System.out.println();
        System.out.println("First Element : "+ deque1.getFirst()); //output 5
        System.out.println("Last Element : "+ deque1.getLast()); //output 25

        deque1.removeFirst();// Removes 5
        System.out.println("Removed Last element: "+ deque1.pollLast()); //Removes 25

        //Current Deque : 10, 20
        System.out.println();
        System.out.println("Final Deque 1 : ");
        for(int num : deque1){
            System.out.println(num);
        }
    }
}
