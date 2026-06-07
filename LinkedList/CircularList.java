package LinkedList;

public class CircularList {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    
    // add at first

    public void addFirst(int data ) {
        Node newNode = new Node(data);
        size++;

        if(head == null) {
            head = tail = newNode;
            head.next = head;
        }  else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }


    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        
        if(head == null) {
            head = tail = newNode;
            head.next = head;
        }

        tail.next = newNode;
        tail = newNode;
        tail.next = head;

    }


    public void print() {
        Node temp = head;
        // Node temp = head;

        do{
            System.out.print(temp.data + " -> ");
            temp = temp.next;

        } while(temp != head);

        // System.out.println("head");
    }


    public int removeFirst() {

        int val = head.data;

        if(head == null) {
            System.out.println("LL is empty");
            return -1;
        }

        head = head.next;
        tail.next = head;

        size--;


        return val;

    }


    public int removeLast() {
        int val = tail.data;

        if(head == null) {
            System.out.println("LL is empty");
            return -1;
        }
        if(size == 1) {
            head = tail = null;
            return val;
        }


        Node temp = head;

        do {
            temp = temp.next;
        } while(temp.next != tail);

        tail = temp;
        tail.next = head;


        return val;

    }

    public static void main(String args[]) {
        CircularList ll = new CircularList();

        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.addLast(4);


        // ll.removeFirst();
        // ll.removeLast();

        ll.print();
    }
}
