//generics class

class Box<T>{

    T value;

}

public class Test135{

    public static void main(String[] args){

        Box<Integer> a = new Box<>();
        a.value = 500;

        Box<String> b = new Box<>();
        b.value = "Hello Java";

        System.out.println(a.value);
        System.out.println(b.value);




    }


}