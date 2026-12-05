package Collection_Framework.Collection.Queue.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;

//SynchronousQueue is a thread-safe BlockingQueue with zero capacity.
//When a Producer produces an element, it cannot be stored in the queue.
// The Producer has to wait until the Consumer consumes that element.
// Similarly, the Consumer waits until the Producer produces an element.
//put() completes only when the element is transferred to the Consumer.



    public class SynchronousQueueDemo {

        public static void main(String[] args) {

            BlockingQueue<String> queue = new SynchronousQueue<>();

            Thread producer = new Thread(() -> {
                try {
                    System.out.println("Producer is waiting to transfer...");
                    queue.put("Hello from producer!");
                    System.out.println("Producer has transferred the message.");

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Producer was interrupted.");
                }
            });

            Thread consumer = new Thread(() -> {
                try {
                    System.out.println("Consumer is waiting to receive...");
                    String message = queue.take();
                    System.out.println("Consumer received: " + message);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Consumer was interrupted.");
                }
            });

            producer.start();
            consumer.start();
        }
    }