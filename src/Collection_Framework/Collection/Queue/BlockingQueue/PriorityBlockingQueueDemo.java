package Collection_Framework.Collection.Queue.BlockingQueue;

import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

//Uses Binary heap(min Heap) same as Priority queue
//unbounded, so put won't block
//Head is based on their natural ordering or a provided comparator(for custom sorting)
public class PriorityBlockingQueueDemo {
    public static void main(String[] args) {

        //here initial capacity does not mean bounded or its size would not increase
        //it just means that its initial size is 11 after that it will grow dynamically
        BlockingQueue<String> queue = new PriorityBlockingQueue<>(11, Comparator.reverseOrder());

        queue.add("banana");
        queue.add("apple");
        queue.add("cherry");

        while(!queue.isEmpty()){
            System.out.println(queue.poll());
        }


    }
}
