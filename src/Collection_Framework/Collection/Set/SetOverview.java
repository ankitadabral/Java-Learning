package Collection_Framework.Collection.Set;

//Set is a collection that cannot contain duplicate elements
//Faster operation as it is based on principle of hashmap
//Just like Map it has
//Map ----> HashMap, LinkedHashMap, TreeMap, EnumMap
//Set ----> HashSet, LinkedHashSet, TreeSet, EnumSet
//Here in Set we do not have any key value pair
//keys of a Map are set as they are unique
// It has methods just as list as it is extending Collection Interface


import java.util.*;
import java.util.concurrent.ConcurrentSkipListSet;

public class SetOverview {
    public static void main(String[] args) {
   // Set is an interface, HashSet is its implementation class
        Set<Integer> set = new HashSet<>();
        set.add(90);
        set.add(12);
        set.add(6);
        set.add(23);
        set.add(23);// duplicate will store only once
        set.add(35);

        // In output duplicate elements will not come
        // but the output will be unordered just like HashMap
        System.out.println("HashSet: "+set);

        // If we want output in ordered manner then we can use LinkedHashSet
        //same as Linked HashMap
        Set<Integer> set1 = new LinkedHashSet<>();
        set1.add(90);
        set1.add(12);
        set1.add(6);
        set1.add(23);
        set1.add(23);// duplicate will store only once
        set1.add(35);
        System.out.println("LinkedHashSet: "+set1);
        set1.clear();
        System.out.println("LinkedSet is empty or not : "+set1.isEmpty());

        //If we want the output in sorted manner then we can use TreeSet
        //same as TreeMap

        NavigableSet<Integer> set2 = new TreeSet<>();
        set2.add(90);
        set2.add(12);
        set2.add(6);
        set2.add(23);
        set2.add(23);// duplicate will store only once
        set2.add(35);
        System.out.println("TreeSet: "+set2);
        System.out.println("Print tree set.contains : "+set2.contains(34));
        //we can also use loop

        System.out.println();
        System.out.println("Printing Tree set by loop : ");
        for(int i : set2){
            System.out.println(i);
        }

        // Method 1  : We can make set or map thread safe by using Collections.synchronizedSet() / Collections.synchronizedMap()
        Set<Integer> integers = Collections.synchronizedSet(set);
        //here the new set integers is synchronized
        //but the original set "set" which we have passed here is not synchronized it is as it is
        //but it is not recommended to use as there is much more blocking as all the methods
        //of set are wrapped around synchronized block
        //and all threads have to wait until another thread is reading or anything

        // so instead of above approach we will use concurrentskiplist set
        //as it has build in thread safety

        Set<Integer> set3= new ConcurrentSkipListSet<>();

        set.add(50);
        set.add(10);
        set.add(30);
        set.add(10);

        System.out.println(set3);

        // We also have unmodifiable set same as unmodifiable map
        Set<Integer> set4 = Set.of(1, 5, 6, 23, 34,56,78);
        // And here there is no restriction like map that only 10 elements we can put

        //And same as map we can also use Collections.set() to make any set unmodifiable
        Set<Integer> unmodified = Collections.unmodifiableSet(set);



    }
}
