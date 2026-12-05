package Collection_Framework.Collection.Queue.Deque;
//not thread safe
//Deque is an interface, and it extends Queue
//Deque is a double ended queue it means
//it allows insertion and deletion of elements from its both ends
//It is versatile than regular queues and stack as
// it support all the operation of both queue and stack

//LinkedList and ArrayDeque both the classes implements Deque

/* INSERTION METHODS

addFirst(Ee) : Insert the element at the front. or throws exception
addLast(E e) :Insert the element at the end. or throws exception
offerFirst(E e) : Insert the element at front if possible
offerLast(E e) : Insert the element at end if possible
 */

/*
REMOVAL METHODS
removeFirst(Ee) : Removes the element at the front. or throws exception
removeLast(E e) :Removes the element at the end. or throws exception
pollFirst(E e) : Removes the element at front if possible or returns nul if empty
pollLast(E e) : Removes the element at end if possible or returns null if empty
 */


/*
EXAMINATION METHODS
peekFirst : Returns but does not remove the first element, or returns null if empty.
peekLast : Returns but does not remove the last element, or returns null if empty.
getFirst : Returns but does not remove the first element, or throws exception if empty
getLast : Returns but does not remove the last element, or throws exception if empty
 */


import java.util.ArrayDeque;
import java.util.Deque;

/*
STACK METHODS

push(E e) : Adds an element at the front (equivalent to addFirst(E e)).
pop(E e) :Removes and returns the first element (equivalent to removeFirst()).
 */
public class DequeDemo_With_ArrayDeque {

    public static void main(String[] args) {

        //Resizable circular array
        //head and tail - no need to shift all the elements only head and tail pointers are shifted
        // Faster iteration as internally Array is used here
        //Low memory as we don't have to store any pointers
        //no null elements allowed
        //Preferable to use ArrayDeque in purpose to use Deque
        //as it is faster and memory efficient

        Deque<Integer> deque1 = new ArrayDeque<>();// Faster iteration as internally Array is used here
        deque1.addFirst(10);
        deque1.addLast(20);
        deque1.offerFirst(5);
        deque1.offerLast(25);
        // 5, 10, 20, 25
        System.out.println("Initial Deque 1 : "+deque1);

        System.out.println();
        System.out.println("First Element : "+ deque1.getFirst()); //output 5
        System.out.println("Last Element : "+ deque1.getLast()); //output 25

        deque1.removeFirst();// Removes 5
        System.out.println("Removed Last element: "+ deque1.pollLast()); //Removes 25

        //Current Deque : 10, 20
        System.out.println();
        System.out.println("Final Deque 1 : ");
        for(int num : deque1){
            System.out.println(num);
        }

    }
}
