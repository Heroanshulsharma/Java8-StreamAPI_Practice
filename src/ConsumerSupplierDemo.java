import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ConsumerSupplierDemo {
    public static void main(String[] args) {
        Consumer<String> consumer = x -> System.out.println("Consumed " +x);
        consumer.accept("Data");

        List<Integer> list = List.of(1,2,3,4,5);
        Consumer<List<Integer>> consumer1 = x->{
          x.forEach(System.out::println);
        };
        consumer1.accept(list);

        Supplier<Integer> supplier = ()-> 100;
        System.out.println(supplier.get());
    }
}
