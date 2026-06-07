package Queue;

import java.util.*;

public class QueueUsingDeque {

    // public static class Queue {

    //     Deque<Integer> deque = new LinkedList<>();

    //     public boolean isEmpty() {
    //         return deque.isEmpty();
    //     }

    //     public void add(int data) {
    //         deque.addLast(data);
    //     }

    //     public int remove() {
    //         if (deque.isEmpty()) {
    //             return -1;
    //         }

    //         return deque.removeFirst();
    //     }

    //     public int peek() {
    //         if (deque.isEmpty()) {
    //             return -1;
    //         }

    //         return deque.getFirst();
    //     }
    // }



    public static int ropes(int arr[], int n) {

        Queue<Integer>  q = new LinkedList<>();


        for(int i=0; i<arr.length; i++) {
            q.add(arr[i]);
        }

        int res = 0;

        while (q.size() > 1) {
            int r1 = q.remove();
            int r2 = q.remove();

            res += (r1 + r2);

            q.add(r1 + r2);

        }

        return res;
    }

    public static void main(String args[]) {

        Stack<Integer> q = new Stack<>();
        int n = 32;

        // for (int i = 1; i <= n; i++) {

        //     int k = i;
        //     while (k > 0) {
        //         int rem = k % 2;
        //         k = k / 2;

        //         q.push(rem);
        //     }

        //     System.out.print(" ");


        //     while (!q.isEmpty()) {
        //         System.out.print(q.peek());
        //         q.pop();

        //     }
        // }




        int arr[] = {4,3,2,6};

        int ans = ropes(arr, 4);

        System.out.println("Cost to connect ropes : " + ans);

    }
}
