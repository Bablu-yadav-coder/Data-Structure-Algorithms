package Queue;

import java.util.*;

public class ReverseQueue {
    
    public static void reverse(Queue<Character> q) {

        Stack<Character> s = new Stack<>();

        while(!q.isEmpty()) {
            s.push(q.remove());
        }

        while(!s.isEmpty()) {
            q.add(s.pop());
        }
    }



    public static void main(String args[]) {
        Queue<Character> q = new LinkedList<>();


        String str = "abcdefghijklmnopqrstuvwxyz";

        for(int i=0;i< str.length(); i++) {
            char ch = str.charAt(i);
            q.add(ch);
        }
        
        reverse(q);
    

        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }

    }
}
