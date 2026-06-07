package Queue;

public class ImplementUsingArray {

    static class Queue {
        static char arr[];
        static int size;
        static int rear;

        Queue(int n) {
            arr = new char[n];
            size = n;
            rear = -1;

        }

        public  boolean isEmpty() {
            return rear == -1;
        }

        public void add(char data) {
            if (size - 1 == rear) {
                System.out.println("Queue is full");
            }

            rear = rear + 1;
            arr[rear] = data;

        }

        public char remove() {

            if (isEmpty()) {
                System.out.println("empty queue!");
                return '?';
            }

            char front = arr[0];

            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }
            rear--;

            return front;
        }

        public char peek() {
            if (isEmpty()) {
                System.out.println("empty queue!");
                return '?';
            }

            return arr[0];
        }
    }

    public static void main(String arge[]) {
        Queue q = new Queue(5);

        q.add('a');
        q.add('b');
        q.add('c');
        q.add('d');

        


        while(!q.isEmpty()) {
            System.out.println( q.peek());
            q.remove();
        }

    }

}
