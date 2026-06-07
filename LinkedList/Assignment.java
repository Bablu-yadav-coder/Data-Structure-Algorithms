package LinkedList;

import LinkedList.LinkedList;
import LinkedList.LinkedList.Node;

public class Assignment {

    public static int countNode(Node head) {
        Node curr = head;
        int count = 0;

        while (curr != null) {
            count++;
            curr = curr.next;
        }

        return count;
    }

    public static Node getIntersection(Node head1, Node head2) {
        Node curr1 = head1;
        Node curr2 = head2;

        while (curr1 != null && curr2 != null) {
            if (curr1 == curr2) {
                return curr1;
            }

            curr1 = curr1.next;
            curr2 = curr2.next;
        }

        return null;

    }

    public static Node interSection(Node head1, Node head2) {

        int len1 = countNode(head1);
        int len2 = countNode(head2);

        if (len1 > len2) {
            int diff = len1 - len2;

            for (int i = 0; i < diff; i++) {

                head1 = head1.next;
            }

            return getIntersection(head1, head2);
        } else {
            int diff = len2 - len1;

            for (int i = 0; i < diff; i++) {
                // if (head2 == null)
                // return null;

                head2 = head2.next;
            }
            return getIntersection(head1, head2);
        }

    }

    public static void print(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.println();
    }

    // remove n nodes after m nodes

    public static void remove_n_node_after_n_nodes(Node head, int n, int m) {
        Node curr = head;

        while (curr != null) {
            Node temp2 = null;

            for (int i = 1; i < m && curr != null; i++) {
                curr = curr.next;
            }

            if (curr == null) {
                return;
            }

            temp2 = curr.next;

            for (int i = 0; i < n && temp2 != null; i++) {
                temp2 = temp2.next;
            }

            curr.next = temp2;
            curr = temp2;
        }

    }

    // swap two nodes

    public static void swapNodes(int x, int y, Node head) {

        if (x == y) {
            return;
        }

        Node prevX = null, currX = head;
        while (currX != null && currX.data != x) {
            prevX = currX;
            currX = currX.next;
        }

        Node prevY = null, currY = head;
        while (currY != null && currY.data != y) {
            prevY = currY;
            currY = currY.next;
        }

        if (currX == null || currY == null)
            return;



        if (prevX != null) {
            prevX.next = currY;
        } else {
            head = currY;
        }

        if (prevY != null) {
            prevY.next = currX;
        } else {
            head = currX;
        }


        Node temp = currX.next;
        currX.next = currY.next;
        currY.next = temp;


    }


    

    public static void main(String args[]) {


        Node head1 = new Node(1);
        Node second = new Node(2);
        Node third = new Node(3);
        Node forth = new Node(4);
        Node fiveth = new Node(5);
        Node sixth = new Node(6);
        Node seven = new Node(7);
        Node eight = new Node(8);

        head1.next = second;
        second.next = third;
        third.next = forth;
        forth.next = fiveth;
        fiveth.next = sixth;
        sixth.next = seven;
        seven.next = eight;

        Node head2 = new Node(3);
        Node second2 = new Node(4);
        Node third2 = new Node(5);

        head2.next = second2;
        second2.next = third2;
        third2.next = sixth;

        // print(head2);
        // print(head1);

        // Node getIntersectionPoint = interSection(head1, head2);

        // if (getIntersectionPoint == null) {
        // System.out.println("No intersection in this linkedlists");
        // } else {
        // System.out.println("Intersection point node -> " +
        // getIntersectionPoint.data);
        // }

        print(head1);

        // remove_n_node_after_n_nodes(head1, 2, 3);

        swapNodes(2, 8, head1);

        print(head1);

    }
}
