package Stack;

import java.util.*;

public class NextGeater {

    public static void nextGreater(int ele[], int nextGreater[]) {
        Stack<Integer> s = new Stack<>();

        for (int i = ele.length - 1; i >= 0; i--) {

            while (!s.isEmpty() && ele[i] > ele[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = ele[s.peek()];
            }

            s.push(i);

        }

    }

    public static void prevGreater(int ele[], int nextGreater[]) {
        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < ele.length; i++) {

            while (!s.isEmpty() && ele[i] > ele[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = ele[s.peek()];
            }

            s.push(i);

        }

    }



    public static void nextSmallest(int ele[], int nextGreater[]) {
        Stack<Integer> s = new Stack<>();

        for(int i=ele.length-1; i>=0; i--) {


            while(!s.isEmpty() && ele[i] < ele[s.peek()]) {
                s.pop();
            }

            if(s.isEmpty()) {
                nextGreater[i] = -1;
            } else {
                nextGreater[i] = ele[s.peek()];
            }

            s.push(i);

        }



    }



    public static void main(String arge[]) {

        int ele[] = { 7, 5, 8, 4, 2, 6, 3 };
        int nextGreater[] = new int[ele.length];

        nextSmallest(ele, nextGreater);

        for (int i = 0; i < nextGreater.length; i++) {
            System.out.print(nextGreater[i] + " ");
        }

        System.out.println();

    }
}
