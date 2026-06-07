package Queue;

public class CircularQueue {

    static class Queue {
        static int arr[];
        static int size, rear, front;

        Queue(int n) {
            arr = new int[n];
            size = n;
            rear = -1;
            front = -1;
        }

        public  boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        public  boolean isFull() {
            return (rear + 1) % size == front;
        }

        public  void add(int data) {
            if (isFull()) {
                System.out.println("queue is full");
                return;
            }

            if (front == -1) {
                front = 0;
            }

            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        public int remove() {
            if (isEmpty()) {
                System.out.println("empty queue");
                return -1;
            }

            int res = arr[front];
            if (front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % size;
            }

            return res;
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[front];
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue(2);

        q.add(1);
        q.add(2);
        System.out.println(q.remove());
        q.add(4);
        System.out.println(q.remove());

        q.add(5);
        System.out.println(q.remove());
        q.add(3);



        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }

}
