package Streams_API;
//Streams is a feature introduced in Java 8
//With the help of which we will process collections of data in a functional and declarative manner
//A Stream in Java is a sequence of elements that allows us to process data from a collection using operations like filtering, sorting, and mapping.
//Simplifies Data Processing
//Embrace Functional Programming
//Improve Readability and Maintainability
//Enable Easy Parallelism

//Note :
//Stream does not store data; it processes data from a source like a Collection.
//Stream does not modify the original Collection.
//A Stream can be consumed only once.

//How To use Streams?
//Source, intermediate operations, terminal operations

//STREAM OPERATIONS:
//          Type	                      Examples	                   Purpose
//Intermediate Operations	       filter(), map(), sorted()	     Data ko process karti hain
//Terminal Operations	          forEach(), collect(), count()  	Processing ko complete karti hain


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


//TERMINAL OPERATIONS -- Terminal Operations are operations that produce a final result or output from a Stream and end the Stream pipeline.
//Terminal Operations end the Stream pipeline.
//They trigger the execution of Intermediate Operations.
//After a Terminal Operation, the Stream cannot be reused.
//They may return a value or nothing (void).
// for each() -- is used to perform an action on each element of a Stream.
//It accepts a Consumer and returns void
//count() --- is used to count the number of elements in a Stream.
//It accepts no argument or nothing and return long
//collect() -- is used to collect the elements of a Stream into a Collection or another result container.
//It accepts Collector and returns R(result type)
//ex-   .collect(Collectors.toList());


import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        //here numbers is the source
        List<Integer> numbers = Arrays.asList(1, 4, 5, 8, 9, 45, 3, 4);
        System.out.println("Count of even numbers in list with the help of streams : "
                + numbers.stream().filter(n -> n % 2 == 0).count());

        //Summary – Ways to create Streams
//Method	                Purpose
//1. collection.stream()	 Collection se Stream
        List<Integer> number = Arrays.asList(10, 20, 30, 40);
        Stream<Integer> s = number.stream();

//2. Arrays.stream()	     Array se Stream
        int[] num = {10, 20, 30, 40};
        IntStream x = Arrays.stream(num);

//3. Stream.of()	         Direct elements se Stream
        Stream<Integer> s1 = Stream.of(10, 20, 30, 40);

//4. Stream.empty()	     Empty Stream
        Stream<String> s2 = Stream.empty();

//5. Stream.generate()	     Supplier se elements generate
        Stream<String> s3 = Stream.generate(() -> "Hello");
        s3.limit(3).forEach(System.out::println);

//6. Stream.iterate()	     Previous element ke basis par next element generate(it accepts a value as startting point and unary element)
        Stream<Integer> s4 = Stream.iterate(1, n -> n + 1);
        s4.limit(5).forEach(System.out::println);

// Important: generate() and iterate() generally create infinite Streams. Therefore,
// it is useful to use limit() with them to restrict the number of elements.


    }
}
