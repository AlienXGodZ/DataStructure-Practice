import java.util.ArrayList;
import java.util.List;

public class Test141{

    static void addnumber(List<? super Integer> num){

        num.add(10);
        num.add(20);
        num.add(30);

    }

    public static void main(String[] args){

        List<Integer> a = new ArrayList<>();

        List<Object> b = new ArrayList<>();

        List<Number> c = new ArrayList<>();

        addnumber(a);

        addnumber(b);

        addnumber(c);

        System.out.println(a);

        System.out.println(b);

        System.out.println(c);


    }

}