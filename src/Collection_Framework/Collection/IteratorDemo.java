package Collection_Framework.Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
//It is used to traverse through the collections of java
// Iterable is an interface.
// Collection interface extends Iterable.
// All collection classes indirectly implement Iterable.
// Iterable provides the iterator() method, which returns an Iterator object.

//Iterator is an interface
//It contains /declares hasnext, next, remove method

//NOTE : The iterator() method of the Iterable interface returns an object of type Iterator.


public class IteratorDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(7);
        list.add(8);
        list.add(0);

        for(int i: list){
            System.out.println(i);
        }
        System.out.println();

// The compiler internally translates the for-each loop into an Iterator-based loop for Iterable objects.
// The iterator() method of the Iterable interface returns an object of type Iterator.

        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext()) {
            System.out.println(itr.next());
        }
        System.out.println();

        //iterator provides the functionality of removing a element while iterating
        Iterator<Integer> itr1 = list.iterator();
        while(itr1.hasNext()) {
            Integer number = itr1.next();
            if(number % 2 == 0) {
                itr1.remove();
            }
        }

        System.out.println(list);
    }
}
