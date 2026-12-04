public class Test138 {

    static <T,U> void display(T u,U s){

        System.out.println(u);
        System.out.println(s);

    }

    public static void main(String[] args){

        display("Java",100);
        display(10.5,"Hello");

    }

}
