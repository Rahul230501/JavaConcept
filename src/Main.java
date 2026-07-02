import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> first = List.of(1,3,5,7,9);
        int product = 1;
        Integer reduce = first.stream().map(a -> a * a).reduce(1, (a, b) -> a * b);
        System.out.println(reduce);
    }
}
