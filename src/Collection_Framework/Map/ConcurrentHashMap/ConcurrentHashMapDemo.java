package Collection_Framework.Map.ConcurrentHashMap;

import java.util.concurrent.ConcurrentHashMap;

// ConcurrentHashMap class implements concurrent Interface
// ConcurrentHashMap was introduced to overcome the performance issues of Vector, Stack, and Hashtable,
// where synchronized methods can cause threads to wait, reducing performance.
//Duplicate keys are not allowed
//Null keys and values are not allowed
//It is thread safe but note sorted

//Java 7 ----> segment based locking ---> 16 segments(by default) -----> smaller HashMaps
// Only the segment being written to or read from is locked other segments are not locked
//read : Operation does not require locking unless there is a write operation happening on the same segment
// write : operation will acquire lock of a particular segment

// Java 8 ---> no segmentations
// It uses Compare and Swap (Set) approach ---> no locking except resizing or re locking
// CAS - Thread A last saw ---> x = 42
//       thread A work --->   x = 50
// then CAS will first compare if x is still 42 then change it to 50 else do not change and retry(means again CAS)
//so in this above case there is no locking it is just a process
//in case of locking only the particular bucket will get blocked

// And here in concurrent hashMap resizing does not happen like HashMap where the
//array size gets double
//instead here will be incremental resizing happens it means firstly 1 bucket more will be added
public class ConcurrentHashMapDemo {
    public static void main(String[] args) {

        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

        // Adding elements
        map.put(101, "Ankita");
        map.put(102, "Rahul");
        map.put(103, "Vivek");

        // Accessing elements
        System.out.println(map.get(101));

        // Updating value
        map.put(101, "Ankita Dabral");

        // Removing element
        map.remove(102);

        // Printing map
        System.out.println(map);
    }
}