package Stack;

import java.util.Stack;

public class StackUsingLinkedList {

    // static class Node {
    // int data;
    // Node next;

    // Node(int data) {
    // this.data = data;
    // this.next = null;
    // }

    // }

    // static class Stack {

    // static Node head;

    // public static boolean isEmpty() {
    // return head == null;
    // }

    // public void push(int data) {
    // Node newNode = new Node(data);
    // if (isEmpty()) {
    // head = newNode;
    // return;
    // }

    // newNode.next = head;
    // head = newNode;

    // }

    // public int pop() {

    // if (isEmpty()) {
    // return -1;
    // }

    // int top = head.data;

    // head = head.next;

    // return top;
    // }

    // public int peek() {

    // if (isEmpty()) {
    // return -1;
    // }
    // return head.data;
    // }
    // }

    public static void pushAtBottom(int data, Stack<Integer> s) {

        if (s.isEmpty()) {
            s.add(data);
            return;
        }

        int top = s.pop();

        pushAtBottom(data, s);
        s.push(top);

    }

    public static String reverseString(String str) {
        Stack<Character> s = new Stack<>();

        int idx = 0;

        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder sb = new StringBuilder("");

        while (!s.isEmpty()) {
            char top = s.pop();

            sb.append(top);
        }

        return sb.toString();

    }

    public static void printStack(Stack<Integer> s) {

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();
        }
    }

    public static void reverseStack(Stack<Integer> s) {

        if (s.isEmpty()) {
            return;
        }

        int top = s.pop();
        reverseStack(s);

        pushAtBottom(top, s);
    }

    public static void main(String args[]) {
       
        Stack<Integer> s = new Stack<>();

      s.push(1);
      s.push(2);
      s.push(3);
      s.push(4);



      reverseStack(s);


      System.out.println("reversed stack");

      printStack(s);

    }
}
