import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
        Predicate<Integer> isEven = x-> x%2==0;
        System.out.println(isEven.test(4));

        Predicate<String> startWithA = x->x.toLowerCase().startsWith("a");
        Predicate<String> endsWithL = x->x.toLowerCase().endsWith("l");
        Predicate<String> aWithL= startWithA.and(endsWithL);

        System.out.println(aWithL.test("Anshul"));
    }
}
