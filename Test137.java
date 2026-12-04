class student<T,U>{

    T name;
    U age;

    student(T name, U age){

        this.name = name;
        this.age = age;

    }

    void display(){

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

    }

}

public class Test137 {

    public static void main(String[] args){

        student<String,Integer> s1 = new student<>("Allen",18);

        s1.display();

    }

}
