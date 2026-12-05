package Collection_Framework.Collection.Queue;

import java.util.LinkedList;

//not thread safe
//Queue is data structure based on FIFO principle (First in first out)
//Elements are added in the last end and removed from first end

//Linked List implements both List and Queue Interface
public class LinkedList_As_Queue {
    public static void main(String[] args) {
        //As we know Linked list can act/behave as Stack so as
        //LinkedList can behave as Queue as well
        //As we can see below we have added the elements in the last end
        //and removed from first end
        LinkedList<Integer> list = new LinkedList<>();
        //adding elements from the last end
        list.addLast(1); // in queue the element insertion is called "enqueue"
        list.addLast(2);
        list.addLast(3);
        System.out.println("Initial List as Queue : "+list);

        //removing elements from first end
        //in queue element removal is called as "dequeue"
        System.out.println("Removing first element from the List as Queue :" +list.removeFirst());

        //in queue this insertion is called "peek" means to check what is at the top
        System.out.println("Get first element "+ list.getFirst());

    }
}
