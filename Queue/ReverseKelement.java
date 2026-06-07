package Queue;

import java.util.*;

public class ReverseKelement {

    public static void reverseKElementfromQueue(Queue<Integer> q, int k) {
        int size = q.size() - k;
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < k; i++) {
            s.push(q.remove());
        }

        while (!s.isEmpty()) {
            q.add(s.pop());
        }

        for (int i = 0; i < size; i++) {
            q.add(q.remove());
        }

    }

    public static void main(String args[]) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 1; i <= 10; i ++) {
            q.add(i);
        }

        reverseKElementfromQueue(q, 5);


        while(!q.isEmpty()) {
            System.out.print(q.remove() + " ");

        }

    }

}
