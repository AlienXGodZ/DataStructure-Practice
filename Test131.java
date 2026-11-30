public class Test131 {

    static class Node{

        int data;
        Node next;

        Node(int data){

            this.data = data;
            this.next = null;

        }

    }

    static class Queue{

        Node front;
        Node rear;

        void enqueue(int data){

        Node newnode = new Node(data);

        if(front == null){

            front = newnode;
            rear = newnode;

        }

        else{

            rear.next = newnode;

            rear = newnode;

        }

        }

        void dequeue(){

            if(front == null){

                System.out.println("Queue is Empty");
                return;

            }

            int removed = front.data;

            front = front.next;

            if(front == null){

                rear = null;

            }

            System.out.println("Deleted: " + removed);

        }

        void peek(){

            if(front == null){

                System.out.println("Queue is Empty");
                return;

            }

            System.out.println("First Element: " + front.data);

        }

        boolean isEmpty(){

            return front == null;

        }

        void display(){

            if(front == null){

                System.out.println("Queue is Empty");
                return;

            }

            Node temp = front;

            while(temp != null){

                System.out.print(temp.data + " ");
                temp = temp.next;

            }

            System.out.println();

        }

    }

    public static void main(String[] args){

        Queue q = new Queue();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.peek();

        q.dequeue();

        q.display();

        System.out.println(q.isEmpty());

    }

}
