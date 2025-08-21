import java.util.function.Function;

public class FunctionDemo {
    public static void main(String[] args) {
        Function<Integer, Integer> doubleIt = x-> x*2;
        Function<Integer, Integer> tripleIt = x-> x*3;

        System.out.println(doubleIt.apply(5));
        System.out.println(tripleIt.apply(5));

        System.out.println(doubleIt.andThen(tripleIt).apply(5));
        System.out.println(doubleIt.compose(tripleIt).apply(5));

        Function<Integer, Integer> identity = Function.identity();
        System.out.println(identity.apply(5));

    }
}
