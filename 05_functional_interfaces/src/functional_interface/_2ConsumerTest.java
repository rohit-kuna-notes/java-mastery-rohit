package functional_interface;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class _2ConsumerTest {
    public static void main(String[] args) {

        // Consumer takes input but doesn't return anything 

        // Consumer<T>
        Consumer<Integer> printInteger = x->System.out.printf("%d is an integer\n", x);
        printInteger.accept(2);
        
        // BiConsumer<T,U>
        BiConsumer<String,Integer> charTimes = (str,n)->System.out.println(str + " : " + n + " times");
        charTimes.accept("a", 2);

        // forEach takes consumer
        List.of(1,2,5).stream().forEach(x->System.out.println(x));
        // Or
        List.of(1,2,5).stream().forEach(System.out::println); // method ref

        // peek takes consumer for debugging, i.e. check what remains after filter before wrapping it in te list
        List.of(14,67,8,90).stream().filter(x->x%2==0).peek(z->System.out.printf("%d is even\n",z)).toList();

        Consumer<String> printLower = str->System.out.print(str.toLowerCase());
        Consumer<String> printUpper = str->System.out.println(str.toUpperCase());

        // andThen like predicate to join two consumers to make a new one
        Consumer<String> lowerThenUpper = printLower.andThen(printUpper);
        lowerThenUpper.accept("SomEThiNg");
    }
}
