package Queue;

public class QueueUsingLL {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static Node head;
    static Node tail;

    public static class Queue {

        public boolean isEmpty() {
            return head == null && tail == null;
        }

        public void add(int data) {

            Node newNode = new Node(data);

            if (head == null) {
                head = tail = newNode;
                return;
            }

            tail.next = newNode;
            tail = newNode;
        }

        public int remove() {

            if (head == null) {
                return -1;
            }

            int val = head.data;

            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;

            }

            return val;
        }

        public int peek() {
            if (head == null) {
                return -1;
            }

            return head.data;
        }

    }

    public static void main(String args[]) {
        Queue q = new Queue();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(2);
        q.add(5);

        System.out.println(q.remove());

        System.out.println(q.peek());


    }
}
