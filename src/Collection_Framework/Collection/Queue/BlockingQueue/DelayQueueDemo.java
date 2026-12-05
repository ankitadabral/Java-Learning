package Collection_Framework.Collection.Queue.BlockingQueue;

//It is unbounded thread safe blocking queue
//here put() is not blocking as it is unbounded queue
//but take() will wait until there is element available in the queue
//Elements can only be taken from the queue when their delay has expired
//Useful for scheduling tasks to be executed after a certain delay
//internally priority queue is used here

//here in DelayQueue we can only give objects those implements Delayed interface
// Delayed interface provide 2 methods :
// getDelay() - It returns the remaining delay time before an element becomes available.
//compareTo() - It decides the priority of the task that which task should come first

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class DelayQueueDemo {

    public static void main(String[] args) throws InterruptedException {

        BlockingQueue<DelayedTask> queue = new DelayQueue<>();
        queue.put(new DelayedTask("Task 1",5,TimeUnit.SECONDS));
        queue.put(new DelayedTask("Task 2",12,TimeUnit.SECONDS));
        queue.put(new DelayedTask("Task 3",2,TimeUnit.SECONDS));

        while(!queue.isEmpty()){
            DelayedTask task = queue.take(); //blocks until a task delay is expired
            System.out.println("Executed : " + task.getTaskName() + " at " + System.currentTimeMillis());
        }


    }
}


class DelayedTask implements Delayed{

    private final String taskName;
    private final long startTime;

    public DelayedTask(String taskName,long delay, TimeUnit unit){
        this.taskName = taskName;
        this.startTime =System.currentTimeMillis() + unit.toMillis(delay);
    }
    @Override
    public long getDelay(TimeUnit unit) {
       long remaining = startTime-System.currentTimeMillis();
       return unit.convert(remaining, TimeUnit.MILLISECONDS);
    }



    @Override
    public int compareTo(Delayed o) {
        if(this.startTime < ((DelayedTask) o).startTime){
            return -1;
        }
        if(this.startTime < ((DelayedTask) o).startTime){
            return 1;
        }
        return 0;


        }
    public String getTaskName() {
        return taskName;
    }

    }

