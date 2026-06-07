package LinkedList;

public class LinkedList {

    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;
    public static int size;

    // methods

    public void addFirst(int data) {

        // create a new Node

        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
        }

        // newNode point to the head

        newNode.next = head;

        // now head will be newNode

        head = newNode;
    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
        }

        newNode.next = null;

        tail.next = newNode;
        tail = newNode;

    }

    public void add(int data, int idx) {

        if (size < 2) {

            System.out.println("Size should be greater than 2");
            return;
        }

        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        size++;

        Node temp = head;
        int i = 0;

        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void printLL(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");

    }

    public int removeFirst() {

        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        } else if (size == 0) {
            return Integer.MAX_VALUE;
        }

        int val = head.data;
        head = head.next;
        size--;

        return val;
    }

    // remove last node from linked list

    public int removeLast() {

        int val = tail.data;

        if (size == 1) {
            head = tail = null;
            size = 0;
            return val;
        } else if (size == 0) {
            System.out.println("Linked list is empty");
            return Integer.MIN_VALUE;
        }

        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        prev.next = null;
        tail = prev;
        size--;

        return val;

    }

    public int search(int data) {
        Node temp = head;
        int idx = 0;

        while (temp != null) {

            if (temp.data == data) {
                return idx;
            } else {
                temp = temp.next;
                idx++;
            }

        }

        return -1;

    }

    public int recursiveSearch(int data, int idx, Node node) {
        if (size == 0) {
            System.out.println("LL is Empty");
            return -1;
        }

        if (node == null) {
            System.out.println("Element not found");
            return -1;
            // return;
        }

        Node temp = node;
        if (temp.data == data) {
            // System.out.println("element Found at index : " + idx);
            return idx;
        }

        return recursiveSearch(data, idx + 1, temp.next);

    }

    public static Node reverse(Node head) {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }

        return prev;
    }

    // delete node from at index

    public int delete(int index) {

        if (index > size) {
            System.out.println("Index is greater than size");
            return -1;
        }

        Node prev = head;

        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }

        Node next = prev.next.next;
        int val = prev.next.data;
        prev.next = next;

        return val;
    }

    // remove nth node from end

    public static int removeNode(int n) {

        if (n > size) {
            System.out.println("invalid");
            return -1;
        }

        Node prev = head;

        if (size == n) {
            int val = head.data;
            head = head.next;

            return val;
        }

        for (int i = 1; i < size - n; i++) {
            prev = prev.next;
        }

        Node next = prev.next.next;
        int val = prev.next.data;
        prev.next = next;

        return val;
    }

    public static Node middle(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

        }

        // System.out.println("Index of middle Node : " + i);

        // System.out.println(slow.data);

        return slow;
    }

    public static int size(Node head) {
        Node temp = head;
        int i = 0;

        while (temp != null) {
            i++;
            temp = temp.next;
        }

        return i;
    }

    public static boolean isPalindrome(Node head) {

        Node middle = middle(head);

        Node right = reverse(middle);

        Node left = head;

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }

            left = left.next;
            right = right.next;
        }

        return true;
    }

    // detect cycle in a linkedlist

    public static boolean detect() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (slow == fast) {
                return true;

            }
        }

        return false;

    }

    public static void removeCycle() {

        // detect cycle
        // slow = head // when slow & fast met
        // then fast & slow met second time fast -> previous.next = null;

        Node slow = head;
        Node fast = head;
        boolean cycle = false;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        if (cycle == false) {
            return;
        }

        slow = head;
        Node prev = null;
        while (fast != slow) {
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }

        prev.next = null;

    }

    public static Node oddAndEven(Node head) {

        Node oddLL = new Node(-1);
        Node evenLL = new Node(-1);

        Node odd = oddLL, even = evenLL;

        Node curr = head;

        while (curr != null) {
            if (curr.data % 2 != 0) {
                odd.next = curr;
                odd = odd.next;
            } else {
                even.next = curr;
                even = even.next;
            }
            curr = curr.next;

        }

        odd.next = evenLL.next;
        even.next = null;

        return oddLL.next;

    }

    public static void main(String args[]) {

        LinkedList ll = new LinkedList();

        ll.addFirst(2);
        ll.addLast(3);
        ll.addLast(1);
        ll.addLast(4);
        ll.addLast(2);

        ll.printLL(head);

        Node hNode = oddAndEven(head);

        ll.printLL(hNode);

    }

}
