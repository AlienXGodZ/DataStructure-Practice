import java.util.Arrays;
import java.util.List;

public class Test140 {

    static <T extends Number> double calculatesqauresum(List<? extends Number> num){

        Double sum = 0.0;

        for(Number i : num){

            sum += i.doubleValue() * i.doubleValue();

        }

        return sum;

    }


    public static void main(String[] args){

        List<Integer> numbers =
                Arrays.asList(2, 3, 4);

        System.out.println(calculatesqauresum(numbers));

    }

}
