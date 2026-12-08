public class Test145{

    public static void main(String[] args){

        String s = "Allen123";

        boolean result = s.matches("[A-Za-z][A-Za-z0-9]{5,10}");

        System.out.println(result);

    }

}