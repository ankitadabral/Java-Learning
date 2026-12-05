package Collection_Framework.Collection.Queue.ConcurrentLinkedQueue;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
// ConcurrentLinkedQueue : An implementation class of Queue interface
// that supports lock-free,thread-safe operations
//It does not use locking
//It internally uses CAS mechanism compare and set(swap)
//It does not have put or take methods

public class TaskSubmissionSystem {
    private static Queue<String> taskQueue = new ConcurrentLinkedQueue<>();

    public static void main(String[] args) {

        Thread producer = new Thread(() -> {
            while (true) {
                taskQueue.offer("Task " + System.currentTimeMillis());
            }
        });

        Thread consumer = new Thread(() -> {
            while (true) {
                String task = taskQueue.poll();
                System.out.println("Processing: " + task);
            }
        });

        producer.start();
        consumer.start();
    }
}
