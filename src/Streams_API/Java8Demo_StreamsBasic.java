package Streams_API;

//Java8 introduces -----> minimal code, functional programming
//Java8 introduces -----> lambda expression, Streams, Date & Time API

import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class Java8Demo_StreamsBasic {
    public static void main(String[] args) {

        //Below are the 4 main parts for a stream

        // 1. LAMBDA EXPRESSION - is an anonymous function (no name, no return type, no access modifier)
        Thread t1 = new Thread(() -> {
            System.out.println("hello");
        });

        //lambda expression
        MathOperation sumOperation = (a, b) -> a + b;
        MathOperation subtractOperation = (a, b) -> a-b;
        int res = sumOperation.operate(1,2);
        System.out.println("Lambda expression output : " +res);


        //2. PREDICATE - Predicate<T> - Predicate is a functional interface.
        //And it is a boolean-valued function
        //It has 1 abstract method which is boolean test(T t);

        //Predicate methods
        // test() - abstract method - executes the condition and return boolean
        //and - default method - combine the condition and make a new predicate, returns  predicate
        //or - default method - combine the condition and make a new predicate, returns  predicate
        //negate - default method - Reverse the condition and returns opposite result , returns predicate
        //isEqual() - static method - Use to check the equality  , returns Predicate


        Predicate<Integer> isEven = x -> x%2 ==0;
        System.out.println(isEven.test(4));

        // We can also combine two or more Predicate together
        //here and also return Predicate
        Predicate<String> isWordStartsWithI = x -> x.startsWith("I");
        Predicate<String> isWordEndsWithA = x -> x.endsWith("A");
        Predicate<String> and = isWordStartsWithI.and(isWordEndsWithA);

        System.out.println("Predicate or() output : "+ isWordStartsWithI.or(isWordEndsWithA).test("AnkitA"));
        System.out.println("Predicate and() output : " +and.test("IshitA"));


        //3. FUNCTION - Function<T, R> is a functional interface
        // here T is the input type and R is the Return type
        //It performs the operation
        // It has one abstract method apply(T t),
        // here it accept same type input which we define in Function and return same type output which we define in Function
        //Function has 3 more methods:

        //andThen() - default method - It means execute the first function
        // and make the output of this function to the input of second function , returns a new function
        //compose() - default method - It works exact opposite to andThen() function , returns Function
        // It means execute the second function first and then make the output of this function to the input of first function
        // identify() - static method - It returns the input as it is, means no change , returns a function

        Function<Integer, Integer> doubleIt = x -> x*2;
        Function<Integer, Integer> sumIt = x -> x+3;
        Function<Integer, Integer> andThen = doubleIt.andThen(sumIt);
        System.out.println("Function andThen() output : "+ andThen.apply(3));

        System.out.println("Function compose() output : "+ doubleIt.compose(sumIt).apply(3));
        System.out.println("Function doubleIt output : "+ doubleIt.apply(3));
        System.out.println("Function identify() output : "+ Function.identity().apply(4));


        //4. CONSUMER - consumer<T> is a Functional interface
        //It accepts some input and performs some action on it, but it does not return any value
        // It has one abstract method void accept(T t);
        //It has 1 more method
        //andThen - default method -  combine two consumer, it means first execute the first consumer
        // and then execute the second consumer and here the output for both the consumers is same

        Consumer<Integer> print = x -> System.out.println("Consumer output : "+ x*7);
        print.accept(6);

        List<Integer> list = Arrays.asList(1, 2, 3, 4);
        Consumer<List<Integer>> printList = x -> {
            for(int i : x){
                System.out.println(i);
            }
        };
        printList.accept(list);


        //5. SUPPLIER : Supplier<T> is a functional interface, here T defines which type value supplier will return
        //It means it will not take any input it will just return something means just supply
        //It has 1 abstract method T get() , here T is the return type
        //

        Supplier<LocalDate> currentDate = () -> LocalDate.now();
        System.out.println("Supplier Local Date Output : "+ currentDate.get());

        Supplier<Double> s = () -> Math.random();
        System.out.println("Supplier Math.random : "+ s.get());

        Supplier<String> giveHelloWorld = ()-> "Hello World";
        System.out.println("SUpplier fixed String Output : " + giveHelloWorld.get());



        //COMBINED EXAMPLE OF ABOVE 4 FUNCTIONAL INTERFACES
        Predicate<Integer> predicate = x -> x% 2 ==0;
        Function<Integer, Integer> function = x -> x * x;
        Consumer<Integer> consumer = x -> System.out.println(x);
        Supplier<Integer> supplier = () -> 100;

        if(predicate.test(supplier.get())){
            consumer.accept(function.apply(supplier.get()));
        }

        //BiPredicate, BiFunction, BiConsumer
        //Normal Predicate, Function, Consumer accepts single input type
        //But Bi accepts two arguments or two input type

        BiPredicate<Integer, Integer> isSumEven = (x,y) -> (x+y)%2==0;
        System.out.println("BiPredicate Output : "+ isSumEven.test(4,9));

        BiConsumer<Integer, String> biConsumer = (x, y) -> {
            System.out.println(x);
            System.out.println(y);
        };

        BiFunction<String, String, Integer> biFunction = (x,y)-> (x+y).length();
        System.out.println("biFUnction Output : " + biFunction.apply("Asha", "rehana "));


        // UNARY OPERATOR - UnaryOperator<T> is functional interface which extends Function interface
        // so it has apply() method
        //it is same as function<T, R> but the difference is only that
        //UnaryOperator have same input and output type that's why we have to write the type only once
        //and in Function we have different input and output type, and also we have to write both the type whether they are same or different
        //so we can use this instead of function when we want same input and same output
        // It has only the same methods which are present in Function


        UnaryOperator<Double> discount = price -> price * 0.90;
        System.out.println("UnaryOperator Output : "+ discount.apply(1000.0));


        //BINARY OPERATOR : BinaryOperator<T> is a functional interface, and it extends BiFunction<T, T, F)
        //so it also have apply() method and all the other method present in Bi Function
        //it is same as Bifunction<T,T, R> but the difference is only that
        //UnaryOperator have same two input and output type that's why we have to write the type only once
        //and in BiFunction we can have different input and output type, and also we have to write all the type 3 whether they are same or different
        //so we can use this instead of function when we want same two input and same output
        // It has apply(), andthen() , minBy()(static method), maxby()(static method)


        BinaryOperator<Integer> f = (a, b) -> a + b;
        System.out.println("BinaryOperator Output : "+ f.apply(10, 20));


        //METHOD REFERENCE -  Method Reference is a shorter way of writing a Lambda Expression when we want to call an already existing method.
        //It uses the :: (double colon) operator.
        //Use Method without invoking & in place of lambda expression

        //There are 4 types of Method reference
        //1. Method reference to a Static Method  -  ClassName :: staticMethodName

        //2. Reference to an instance method of a particular object  - object :: instanceMethodName
        //ex - Lambda ----> Consumer<String> c = message -> System.out.println(message);
        //Method Reference:
        //Consumer<String> c = System.out::println;

        //3. Reference to an instance method of an arbitrary object of particular type  - className :: instanceMethodName
        // ex - Lambda ---> Function<String, String> f = str -> str.toUpperCase();
        //Method Reference:
        //Function<String, String> f = String::toUpperCase;


        //4. Reference to a Constructor - ClasName :: new

        // Lambda Expression
        Consumer<String> c = name -> System.out.println(name);
        // Method Reference
        Consumer<String> c1 = System.out::println;

        List<String> students = Arrays.asList("Ram, Tom, Shyam");
        students.forEach(System.out::println);


        //Below is constructor reference
        List<String> names = Arrays.asList("a", "b", "c");
        names.stream().map(MobilePhone::new).collect(Collectors.toList());
    }
}

class MobilePhone{
    String name;

    public MobilePhone(String name) {
        this.name = name;
    }
}

interface MathOperation{
    int operate(int a, int b);
    }

