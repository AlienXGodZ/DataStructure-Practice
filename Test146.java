public class Test146 {

    public static void main(String[] args){

        String s = "AllenAl123";

        boolean result = s.matches("(?=.{5,10}$)[A-Za-z]+[0-9]+");

        System.out.println(result);


    }

}
