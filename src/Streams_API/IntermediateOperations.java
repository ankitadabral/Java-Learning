package Streams_API;
//1. INTERMEDIATE OPERATIONS - are operations that process or transform the elements of a Stream and return another Stream.
//Intermediate Operations return a Stream.
//They are lazy, which means they do not execute until a Terminal Operation is called.

//We can use multiple Intermediate Operations in a single Stream pipeline.

// filter() - filter() is used when we want to select specific elements from a Stream that satisfy a given condition.
//filter returns a stream and accept a predicate

//map() - map() is used to transform each element of a Stream into another value.
// map() returns a stream and accepts a Function

//sorted()  -- sorted() is used to sort the elements of a Stream in ascending or descending order.
//sorted() return Streams and accept nothing in case of natural sorting or ascending sorting
//and accepts Comparator in case of custom sorting or ex descending sorting

//distinct() --distinct() is used to remove duplicate elements from a Stream.
//It does not accept any argument and returns a stream and uses equals method to compare values

//limit () --is used to restrict a Stream to a specified number of elements.
//It accepts a long value and returns a Stream

//skip() --is used to skip a specified number of elements from the beginning of a Stream.


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;


public class IntermediateOperations {
    public static void main(String[] args) {

        List<String> list = Arrays.asList("Akshit","Ram", "Shyam","Akshit", "Ghanshyam");
        //1. filer()
        //here we have created stream and perform a intermediate operations using filter
        //it has returned another stream but it will not execute until we will not run any terminal operation
        Stream<String> filteredStream = list.stream().filter(x -> x.startsWith("A")); // no filtering at this point

        //here we have performed a terminal operation using count and now the intermediate operation will be executed
        long res = list.stream().filter(x -> x.startsWith("A")).count();
        System.out.println("filter() : "+ res);

        //2. map()
        //here we have added method reference instead of x->x.toUppercase
        Stream<String> StringStream = list.stream().map(String::toUpperCase);
        System.out.println("map() : ");
        StringStream.forEach(System.out::println);

        //3. sorted()
        Stream<String> sortedStream = list.stream().sorted();
        Stream<String> sortedStreamUsingComparator = list.stream().sorted((a,b)-> a.length()-b.length());

        System.out.println("sorted : ");
        sortedStream.forEach(System.out::println);

        System.out.println("sorted using comparator : ");
        sortedStreamUsingComparator.forEach(System.out::println);

        //distinct()
        System.out.println(list.stream().filter(x->x.startsWith("A")).distinct().count());

        //5. limit()
        System.out.println(Stream.iterate(1,x-> x+1).limit(100).count());

        //skip()
        System.out.println(Stream.iterate(1,x-> x+1).skip(10).limit(100).count());

    }
}
