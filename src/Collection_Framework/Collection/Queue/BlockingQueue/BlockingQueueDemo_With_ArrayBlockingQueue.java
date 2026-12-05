package Collection_Framework.Collection.Queue.BlockingQueue;

// Blocking Queue is an interface which extends Queue
//It is Thread Safe blocking queue
//Its main purpose is to safely data exchange between multiple threads,
//especially in Producer Consumer Thread(simplifies it)
//Standard Queue(linked list, priority or array queue) ----> immediate operations no wait
//Blocking means to make thread wait until the required condition satisfies

/*
Situation	                                                 Behaviour
Queue is empty and take() is called      	Blocks if the queue is empty until an element becomes available.(blocking method)
Queue is full and put() is called	        Blocks if the queue is full until space becomes available. (blocking method)
Queue is full and offer() is called         Waits until space becomes available, for specified time(non blocking method)
 */


import java.util.Comparator;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

class Producer implements Runnable {
private BlockingQueue<Integer> queue;
private int value =0;

public Producer(BlockingQueue<Integer> queue){
    this.queue = queue;
}
    @Override
    public void run() {
    while (true) {
        System.out.println("Producer Produced : " + value);
        try {
            queue.put(value++);
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer Interrupted");
        }
    }

    }
}

class Consumer implements Runnable{
    private BlockingQueue<Integer> queue;

    public Consumer(BlockingQueue<Integer> queue){
        this.queue = queue;
    }
    @Override
    public void run() {
        while (true){
            try {
                Integer value = queue.take();
                System.out.println("Consumer Consumed : " +value);
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Consumer Interrupted");
            }


        }

    }
}

public class BlockingQueueDemo_With_ArrayBlockingQueue {
    public static void main(String[] args) {

        //ArrayBlocking Queue is the implementation class of Blocking Queue Interface
        //It is a bounded blocking queue backed by an array(circular array)
        //It has a fixed array size which we give during queue creation
        //in initial capacity
        //low memory overhead
        //uses a single lock for both enqueue and dequeue

        //if more threads are present then more wait
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);

        Thread producer = new Thread(new Producer(queue));
        Thread consumer = new Thread(new Consumer(queue));

        producer.start();
        consumer.start();
    }
}


//Instead of put we can use offer as well
//offer() -- inmmediately run no wait
//offer(with tine ) ----- wait for mentioned time before executing
