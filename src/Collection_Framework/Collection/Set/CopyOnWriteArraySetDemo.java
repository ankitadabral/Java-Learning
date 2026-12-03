package Collection_Framework.Collection.Set;

import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

//Thread-Safe
//Copy-On-Write Mechanism
//No Duplicate Elements
//Iterators Do not reflect Modifications
//If we have more read and less write operations then we can use copyonwritearrayset
//And if we have more write operation then we will use concurrentskiplist set
public class CopyOnWriteArraySetDemo {
    public static void main(String[] args) {

        //creating copyonwritearrayset
        CopyOnWriteArraySet<Integer> copyOnWriteArraySet = new CopyOnWriteArraySet<>();

        //creating concurrentskiplistset
        ConcurrentSkipListSet<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();


        //now we will check difference in both
        for(int i =0 ; i<=5; i++){
            copyOnWriteArraySet.add(i);
            concurrentSkipListSet.add(i);
        }

        System.out.println("Initial CopyOnwriteArraySet: "+ copyOnWriteArraySet);
        System.out.println();
        System.out.println("Initial ConcurrentSkipListSet : "+ concurrentSkipListSet);

        //now we are iterating and modifying the copyonwritearrayset simultaneously

        System.out.println("Iterating and modifying CopyOnWriteArraySet : ");
        for(Integer num : copyOnWriteArraySet){
            System.out.println("Reading from copyonwriteset : "+num);
            //Attempting to modify set during iteration
            copyOnWriteArraySet.add(6); //bt this 6 will not come in output between for loop
        }

        System.out.println("CopyOnWriteArraySet after adding 6 : "+ copyOnWriteArraySet);// now here 6 will be present

        System.out.println();


        //now we are iterating and modifying concurrentskiplistset simultaneously
        System.out.println("Iterating and modifying ConcurrentskipListSet : ");
        for(Integer num2 : concurrentSkipListSet){
            System.out.println("Reading from concurrentskipListSet : "+num2);
            //Attempting to modify set during iteration
            concurrentSkipListSet.add(6); //this 6 will get added during this loop only
            //that's why it is weakly consistent because it may get printed or not
        }
    }
}
