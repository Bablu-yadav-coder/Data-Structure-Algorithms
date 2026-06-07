package Queue;

import Queue.QueueUsing2Stacks.Queue;;

public class NonRepeatingChar {

    // first non repeating letter in a stream of characters


    public static void nonRepeatingletter(String str) {


        int freq[] = new int[26];
        Queue q = new Queue();

        for(int i=0; i<str.length(); i++) {

            char ch  = str.charAt(i);
            
            q.add(ch);
            freq[ch-'a']++;

            while(!q.isEmpty() && freq[q.peek() -'a'] > 1) {
                q.remove();
            }

            if(q.isEmpty()) {
                System.out.print(-1 + " ");
            } else {
                System.out.print((char)q.peek()  + " ");
            }
         }

         System.out.println();

    }

    public static void main(String args[]) {


        String str = "aabbccxdb";

        nonRepeatingletter(str);

    }
}
