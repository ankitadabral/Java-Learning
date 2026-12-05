package Streams_API;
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

//reduce() -- is used to combine all the elements of a Stream into a single result.
//It accepts an initial value and a BinaryOperator in this form.
// It returns a single result of the same type as the initial value.

//anyMatch() -- is used to check whether at least one element in a Stream matches the given condition.
//It returns boolean value and accepts predicate

//allMatch() -- is used to check whether all elements in a Stream satisfy the given condition.
//It returns boolean value and accepts predicate

//noneMatch() is used to check whether no element in a Stream matches the given condition.
//It returns boolean value and accepts predicate

//findFirst() -- is used to return the first element of a Stream.
//It accepts nothing and returns Optional<T>  means there would be any value or it will be empty

//findAny() -- is used to return any one element from a Stream.
//It accepts nothing and returns Optional<T>  means there would be any value or it will be empty



import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TerminalOperations {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7);

        //1. collect()
        //here we have first created list into stream
        //and then again converted stream into List with the help of collect
        System.out.println(list.stream().skip(1).collect(Collectors.toList()));
        System.out.println(list.stream().skip(1).toList());

        //2. forEach()
        list.stream().forEach(x-> System.out.println(x));

        //3. reduce()
        Optional<Integer> optionalInteger = (list.stream().reduce((x, y)-> x +y));

        //4. anymatch(), allmatch(), nonematch()
        boolean b = list.stream().anyMatch(x-> x>20);
        System.out.println(b);

        System.out.println(list.stream().allMatch(x-> x<1));

        System.out.println(list.stream().noneMatch(x-> x==0));

        //5. findFirst() , findany()
        //get is use to get the value as the return type here is Optional
        System.out.println(list.stream().findFirst().get());

        System.out.println(list.stream().findAny().get());


    }
}
