public class Test149 {

    public static void main(String[] args){

        String s = "Allenallen123!@#";

        boolean result = s.matches("(?=.{5,20})[A-Z]+[a-z]+[0-9]+[@#$%&*!]+");

        System.out.println(result);

    }

}
