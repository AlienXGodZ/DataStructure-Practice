import java.util.ArrayDeque;
import java.util.Deque;

public class Test133{

    public static void main(String[] args){

        int[] arr = {4, 2, 7, 1, 9, 3};

        int k = 3;

        Deque<Integer> q = new ArrayDeque<>();

        for(int i = 0; i < arr.length; i++){

            if(!q.isEmpty() && q.peekFirst() <= i - k){

                q.removeFirst();

            }

            while(!q.isEmpty() && arr[q.peekLast()] <= arr[i]){

                q.removeLast();

            }

            q.addLast(i);

            if(i >= k - 1){

                System.out.print(arr[q.peekFirst()] + " ");

            }

        }

    }

}