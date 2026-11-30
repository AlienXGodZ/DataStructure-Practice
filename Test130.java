public class Test130 {

    static class Node {

        int data;
        Node next;

        Node(int data) {

            this.data = data;
            this.next = null;

        }

    }

        static class queue{

            Node front;
            Node rear;


        }


    public static void main(String[] args){

        queue q = new queue();

        System.out.println(q.front);
        System.out.println(q.rear);


    }

}
