package Collection_Framework.Map;

// ConcurrentSkipListMap class implements ConcurrentNavigableMap(interface),
// which extends both NavigableMap(Interface) and ConcurrentMap(interface).
//It is a sorted thread safe map

//It Stores data using a Skip List (multi-level linked list) to maintain sorted keys.or vo b layers vala part b
// Uses multiple linked-list levels for faster searching and maintains sorted keys.
// Uses CAS, volatile fields, and logical deletion for thread-safe operations.
// Concurrent access with sorted keys use concurrentskiplist map
// Uses Comparable compareTo() method by default.
// Uses Comparator for custom sorting.


import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentSkipListMapDemo {
    public static void main(String[] args) {
        ConcurrentSkipListMap<Integer, String> map = new ConcurrentSkipListMap<>();

        // Adding elements
        map.put(30, "Ankita");
        map.put(10, "Rahul");
        map.put(20, "Priya");
        map.put(40, "Amit");

        // Displaying map
        System.out.println(map);

        // NavigableMap methods
        System.out.println(map.firstKey());
        System.out.println(map.lastKey());
        System.out.println(map.lowerKey(30));
        System.out.println(map.higherKey(30));

        // Descending order
        System.out.println(map.descendingMap());
    }
}