import java.sql.PreparedStatement;

public class Test148 {

    public static void main(String[] args){

    String s = "ALl123za!@#";

    boolean result = s.matches("(?=.[A-Z]+)(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&*!]).{8,}");

    System.out.println(result);


    }

}
