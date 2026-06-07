package Queue;

import java.util.*;

public class StackUsingDeque {

    public static class Stack {

        Deque<Integer> deque = new LinkedList<>();

        public boolean isEmpty() {
            return deque.isEmpty();
        }

        public void push(int data) {

            deque.addFirst(data);
        }

        public int peek() {
            if (deque.isEmpty()) {
                return -1;
            }

            return deque.getFirst();
        }

        public int pop() {
            if (deque.isEmpty()) {
                return -1;
            }

            return deque.removeFirst();
        }

    }

    public static void main(String args[]) {
        Stack s = new Stack();

        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(5);
        s.push(6);

        

        System.out.println(s.pop());
        System.out.println(s.pop());

        s.push(8);
        s.push(10);

        while (!s.isEmpty()) {
            System.out.print(s.peek() + " ");
            s.pop();
        }
        System.out.println();

    }

}
