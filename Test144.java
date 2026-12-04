import java.util.*;

public class Test144 {

    static void copy(
            List<? extends Number> source,
            List<? super Number> destination
    ) {
        for (Number n : source) {
            destination.add(n);
        }
    }

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(10, 20, 30);

        List<Object> result =
                new ArrayList<>();

        copy(numbers, result);

        System.out.println(result);
    }
}