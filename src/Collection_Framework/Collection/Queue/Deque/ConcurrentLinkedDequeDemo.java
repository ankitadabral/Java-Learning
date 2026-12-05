package Collection_Framework.Collection.Queue.Deque;

//It is implementation class of Deque interface
// It is non-blocking thread safe double ended queue
//Internally uses CAS mechanism (control and set)

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ConcurrentLinkedDequeDemo {

    public static void main(String[] args) {
        ConcurrentLinkedDeque<String> deque = new ConcurrentLinkedDeque<>();
        deque.add("Element 1");
        deque.addFirst("Element 2");
        deque.addLast("Element 3");

        String First = deque.removeFirst();
        String Last = deque.removeLast();

    }
}
