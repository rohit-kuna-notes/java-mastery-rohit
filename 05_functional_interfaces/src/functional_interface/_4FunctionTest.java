package functional_interface;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.UnaryOperator;
public class _4FunctionTest {
    public static void main(String[] args) {
        //Function<T,R> T : input type , R -> output type
        Function<String,Integer> getLength = (str)-> str.length();
        System.out.println(getLength.apply("cool"));

        // BiFunction
        BiFunction<Integer,Integer,Integer> sum = (a,b)->a+b;
        // if a single type then we can write once
        BinaryOperator<Integer> sum2 = (a,b)->a+b;
        // or
        BinaryOperator<Integer> sum3 = Integer::sum; // using Integer.sum()
        System.out.println(sum3.apply(2, 3));

        // IntOperator
        IntBinaryOperator intSum = (a,b)->a+b; // int
        System.out.println(intSum.applyAsInt(2, 6));

        // UnaryOperator
        UnaryOperator<Integer> square = n->n*n;
    }
}
