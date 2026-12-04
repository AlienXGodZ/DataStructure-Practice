interface container<T>{

    void set(T value);

    T get();

}

class box1<T> implements container<T>{

    private T value;

    public void set(T value){

        this.value = value;

    }

    public T get(){

        return value;

    }

}

public class Test142{

    public static void main(String[] args){

        container<Integer> s = new box1<>();

        s.set(10);

        container<String> a = new box1<>();

        a.set("Allen");

        System.out.println(a.get());
        System.out.println(s.get());


    }


}