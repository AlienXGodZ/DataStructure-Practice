public class Test139{

    static <T extends Number> void square(T num){

        Double result = num.doubleValue();

        System.out.println(result * result);

    }

    public static void main(String[] args){

        square(5);
        square(2.5);

    }

}