package Collection_Framework.Map.EnumMap;


import java.util.EnumMap;
import java.util.Map;

// hierarchy :
// AbstractMap (Abstract Class)
//                      ↑   extends
//                   EnumMap
//                      | implements
//          implements Serializable
//          implements Cloneable



// EnumMap is a Map implementation in the Java Collections Framework.
// Keys must be of an Enum type.
// Values can be of any object type.
// Maintains keys in their enum declaration order.
// Uses an array-based data structure internally instead of hashing.
// Uses ordinal indexes to access array positions.
// Does not allow null keys but allows null values.
// It is not thread-safe.
// faster than hashmap
//Memory Efficient
public class EnumMapDemo {
    public static void main(String[] args){
        Map<Day, String> map = new EnumMap<>(Day.class);
        map.put(Day.TUESDAY, "Gym");
        map.put(Day.MONDAY, "Walk");
        System.out.println(map);
        System.out.println(map.get(Day.TUESDAY));
    }
}

enum Day{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
