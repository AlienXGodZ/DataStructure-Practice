//Manual Queue

public class Test129 {

    static class manualQueue {

        int[] queue;
        int size;
        int front;
        int rear;

        manualQueue(int size){

            this.size = size;
            queue = new int[size];
            this.front = -1;
            this.rear = -1;

        }

        void enqueue(int value){

            if(rear == size - 1){

                System.out.println("Queue is full");
                return;

            }

            if(front == -1){

                front = 0;

            }

                rear++;

                queue[rear] = value;

                System.out.println("Inserted: " + value);


            }

        void dequeue(){

            if(front == -1 || front > rear){

                System.out.println("Queue is Empty");
                return;

            }

            int delete = queue[front];

            System.out.println("Deleted:" + delete);

            front++;

            if(front > rear){
                front = -1;
                rear = -1;
            }

        }

        void peek(){

            if(front == -1){

                System.out.println("Queue is Empty");
                return;

            }

            System.out.println("First Element: " + queue[front]);

        }

        void display(){

            if(front == -1){

                System.out.println("Queue is Empty");
                return;

            }else {

                for (int i = front; i <= rear; i++) {

                    System.out.print(queue[i] + " ");

                }

                System.out.println();

            }

            }

            boolean isEmpty(){

               return front == -1;

            }

            boolean isFull(){

            return rear == size - 1;

            }

    }



    public static void main(String[] args){

        manualQueue q = new manualQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();

        q.dequeue();

        q.peek();

        q.display();

        System.out.println("Is Empty: " + q.isEmpty());
        System.out.println("Is Full: " + q.isFull());

    }
}
