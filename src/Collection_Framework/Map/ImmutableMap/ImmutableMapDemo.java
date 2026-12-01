package Collection_Framework.Map.ImmutableMap;

// Immutable Map is not a separate class or interface in Java.
// It is a concept that refers to a Map that cannot be modified.
// Map.of() is a static factory method that returns an unmodifiable Map.
// Map.copyOf() also returns an unmodifiable copy of the given Map.
// The returned object implements the Map interface.
// Modification operations such as put(), remove(), and clear() throw UnsupportedOperationException.
// Map.of() does not allow null keys or null values.
// Java does not provide a separate standard ImmutableMap class.
// Unmodifiable Maps are not necessarily deeply immutable; mutable objects stored as values can still be modified.


import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    public static void main(String[] args) {

        //1 method to create unmodifiable map
        //below we have created a hashmap which is a modifiable
        Map<Integer, String> map1 = new HashMap<>();
        map1.put(1, "A");
        map1.put(2,"B");

        // Below we have used unmodifiableMap static method of Collections utility class
        //to create map 2 an unmodifiable map of map1
        //now it means map2 is unmodifiable but map1 is modifiable
        // if we try to modify map2 then it will throw unsupported modification exception
        Map<Integer, String> map2 = Collections.unmodifiableMap(map1);

        // but above there is one problem if anyone modified map1 then automatically
        //map2 will get modified then due to this from java9 onwards we have Map.of static factory method

        //2 method to create unmodifiable map
        Map<String, Integer> map3 = Map.of("Shubham",56, "Anil", 34, "Siya", 78);
        //now in this case if we try to modify map3
        //then it will throw exception
        //but this Map.of method have limitation
        //which is that we can only give 10 key value pairs in it


        //for more key value pairs we can use Map.ofEntries method

        //3 method to create unmodifiable map
        Map<String, Integer> map4 = Map.ofEntries(Map.entry("Akshit",67), Map.entry("Ankur",78), Map.entry("Sonam",89), Map.entry("Shivani",45));
    }
}
