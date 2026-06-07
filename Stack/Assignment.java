package Stack;

import java.util.Stack;

public class Assignment {

   static class Node {
        int data;
        Node next;

        Node (int data) {
            this.data = data;
            this.next = null;
        }
    }


    public static boolean isPalindrome(Node head) {
        Stack<Integer> s = new Stack<>();

        Node temp = head;


        while(temp != null) {
            s.push(temp.data);
            temp = temp.next;
        }

        temp = head;

        while( !s.isEmpty()) {

            if(temp.data != s.peek()) {
                return false;
            }

            temp = temp.next;
            s.pop();
        }


        return true;

        

    }

    

    public static void main(String args[]) {



        Node head  = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(1);


        boolean isPalindrome = isPalindrome(head);

        System.out.println(isPalindrome);

    }
}
