package LinkedList;

import LinkedList.LinkedList;

// import java.util.LinkedList;

public class LinkedList2 {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;

    public void addLast(int data) {
        Node newNode = new Node(data);
        // size++;

        if (head == null) {
            head = tail = newNode;
        }

        newNode.next = null;

        tail.next = newNode;
        tail = newNode;

    }

    public static Node findMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    public static Node mergeSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }

        Node mid = findMid(head);

        Node rightHead = mid.next;
        mid.next = null;

        Node leftHaft = mergeSort(head); /// left half linked list
        Node rightHalf = mergeSort(rightHead);

        Node newHead = merge(leftHaft, rightHalf);

        return newHead;
    }

    public static Node merge(Node head1, Node head2) {

        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while (head1 != null && head2 != null) {
            if (head1.data < head2.data) {
                temp.next = head1;
                temp = temp.next;
                head1 = head1.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }
        }

        while (head1 != null) {
            temp.next = head1;
            temp = temp.next;
            head1 = head1.next;
        }

        while (head2 != null) {
            temp.next = head2;
            temp = temp.next;
            head2 = head2.next;
        }

        return mergedLL.next;

    }

    public void printLL(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");

    }

    // zig-zag linked list

    public static Node reverse(Node head) {
        Node curr = head;
        Node prev = null;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public static void zigZag(Node head) {

        Node mid = findMid(head);

        Node rightHead = reverse(mid.next);
        mid.next = null;

        Node leftHead = head;

        Node nextL;
        Node nextR;
        while (leftHead != null && rightHead != null) {
            nextL = leftHead.next;
            leftHead.next = rightHead;
            nextR = rightHead.next;
            rightHead.next = nextL;

            leftHead = nextL;
            rightHead = nextR;
        }
    }

    public static void insertion(int arr[]) {


        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i-1;
           
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String arge[]) {

        int arr[] = { 5, 4, 2, 3, 6, 1 };

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        insertion(arr);

        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        // LinkedList2 ll = new LinkedList2();

        // ll.addLast(2);
        // ll.addLast(4);
        // ll.addLast(1);
        // ll.addLast(3);
        // ll.addLast(7);
        // ll.addLast(6);

        // ll.addLast(5);

        // ll.printLL(head);

        // head = mergeSort(head);

        // ll.printLL(head);

        // zigZag(head);
        // System.out.println("\nZig-Zag Linked List................");

        // ll.printLL(head);

    }
}
