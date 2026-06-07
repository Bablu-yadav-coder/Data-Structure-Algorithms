package Queue;

import java.util.*;

public class QueueUsing2Stacks {

    // implement queue using 2 stacks

    // push time complexity  == O(n)  pop -> peek == O(1)

    public static class Queue {

        static Stack<Character> s1 = new Stack<>();
        static Stack<Character> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        public static void add(char data) {
           

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            s1.push(data);

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        public static int peek() {
            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return s1.peek();
        }

        public static int remove() {
            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return s1.pop();
        }

    }


    // implemented queue using 2 stack 

    // pop -> peek == O(n)  , push = > O(1)

    public static class Queue2 {

        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        public void add(int data) {
            s1.push(data);
        }

        public static int peek() {

            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            int top = s2.peek();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return top;
        }

        public static int remove() {

            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            int val = s2.pop();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return val;
        }

    }

    public static void main(String args[]) {

        Queue2 q = new Queue2();

        q.add(1);
        q.add(2);
            q.remove();

        q.add(3);
        q.add(4);

        System.out.println(q.peek());;

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }

    }

}
