interface pair<T,K>{

    void display(T key,K value);

}

class mypair<T,K> implements pair<T,K>{

    public void display(T key,K value){

        System.out.println("Keys: " + key);
        System.out.println("Value: " + value);

    }

}


public class Test143 {

    public static void main(String[] args){

        pair<Integer,String> s = new mypair();

        s.display(1,"Allen");
        s.display(2,"Joan");


    }

}
