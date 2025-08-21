import java.util.List;
import java.util.stream.Collectors;

public class TerminalOps {
    public static void main(String[] args) {
        List<String> list = List.of("Anshul", "Priya", "Tejas", "Ojas","Bindal", "Palak", "Sourabh", "Propti");

        System.out.println(list.stream().filter(x-> x.length()>4).collect(Collectors.toList()));
        System.out.println(list.stream().filter(x-> x.length()==5).toList());

        list.stream().filter(x-> x.length()==5).forEach(x-> {
            System.out.println("element is "+x);
        });

        System.out.println(list.stream().reduce((x,y)-> x+y).get());

        System.out.println(list.stream().filter(x-> x.length()==6).count());

        System.out.println(list.stream().anyMatch(x->x.length()==4));
        System.out.println(list.stream().allMatch(x->x.length()==5));
        System.out.println(list.stream().noneMatch(x->x.length()==3));

        System.out.println(list.stream().findFirst());
        System.out.println(list.stream().findAny());

    }

}
