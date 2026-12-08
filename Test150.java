public class Test150 {

    public static void main(String[] args){

        String s = "allenharvey2005@gmail.com";

        boolean result = s.matches("[a-z0-9._%+-]+@gmail\\.com");

        System.out.println(result);

    }

}
