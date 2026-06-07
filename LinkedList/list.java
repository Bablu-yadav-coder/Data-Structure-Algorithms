package LinkedList;

import java.util.LinkedList;


public class list {
    
    public static void main(String args[]) {

        LinkedList<Integer> ll = new LinkedList<>();

        ll.add(2);
        ll.addFirst(1);
        ll.add(3);
        ll.addLast(4);

        // System.out.println(ll);

        // ll.removeFirst();
        // ll.removeLast();


        LinkedList<Integer> ll2 = new LinkedList<>();

       ll.add(2);
        // ll.addFirst(1);
        ll.add(3);
        // ll.addLast(4);

        
        System.out.println(ll.subList(2,6));
        // ll.set(2, "Amit");
        
        

        // System.out.println(ll.getLast());
    }
}
