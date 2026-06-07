package LinkedList;

import LinkedList.LinkedList;
import LinkedList.LinkedList.Node;


public class swapPairs {


    // swap value -> not node
    public static void swapPairNode(Node head) {

        Node temp = head ;

        while(temp != null) {
            
            int d = temp.data;
            temp.data = temp.next.data;
            temp.next.data= d;

            temp = temp.next.next;

        }

    }
    

      public static void printLL(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");

    }

    


    public static void main(String arhs[]) {

        Node head = new Node(1);

        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next  =  new Node(4);

        head.next.next.next.next = null;

    
        printLL(head);

        swapPairNode(head);

        printLL(head);

    }
}
