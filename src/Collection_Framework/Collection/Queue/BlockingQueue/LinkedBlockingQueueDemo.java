package Collection_Framework.Collection.Queue.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

//It is optionally bounded queue
//means if we define the capacity then it is bounded
//and if we don't define capacity then it is unbounded -- but here is a risk of out of memory exception
// uses TWO separate lock for enqueue and deque operations
// Higher concurrency between producers and consumers


class Producer2 implements Runnable {

    private BlockingQueue<Integer> queue;

    public Producer2(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        int value = 1;

        while (true) {
            try {
                queue.put(value);
                System.out.println("Produced: " + value++);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

class Consumer2 implements Runnable {

    private BlockingQueue<Integer> queue;

    public Consumer2(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {

        while (true) {
            try {
                Integer value = queue.take();
                System.out.println("Consumed: " + value);
                Thread.sleep(20000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}



public class LinkedBlockingQueueDemo {
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new LinkedBlockingQueue<>(5);

        Thread producer = new Thread(new Producer2(queue));
        Thread consumer = new Thread(new Consumer2(queue));

        producer.start();
        consumer.start();
    }
}
