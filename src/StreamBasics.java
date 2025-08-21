import java.util.List;
import java.util.stream.Collectors;

public class StreamBasics {
    public static void main(String[] args) {
        List<String> names = List.of("Anshul", "Priya", "Tejas", "Ojas", "Shubham" , "Priya");

        System.out.println(names.stream().filter(x-> x.startsWith("A")).count());
        System.out.println(names.stream().map(String::toUpperCase).collect(Collectors.toList()));
        System.out.println(names.stream().sorted().collect(Collectors.toList()));
        System.out.println(names.stream().distinct().collect(Collectors.toList()));
        System.out.println(names.stream().limit(4).collect(Collectors.toList()));
        System.out.println(names.stream().skip(4).collect(Collectors.toList()));
        System.out.println(names);

    }
}
