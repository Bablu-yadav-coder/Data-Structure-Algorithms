package Stack;


import java.util.*;

public class StockSpan {


    public static void stockAndSpan(int stocks[], int span[]) {

        Stack<Integer> s = new Stack<>();

        span[0] = 1;
        s.push(0);

        for(int i=1; i<stocks.length; i++) {

            int curr = stocks[i];

            while(!s.isEmpty() && curr > stocks[s.peek()]) {
                s.pop();
            }

            if(s.isEmpty()) {
                span[i] = i + 1;
            } else {
                int prevHigh = s.peek();
                span[i] = i- prevHigh;
            }


            s.push(i);

        }

    }




    public static void span(int stocks[], int span[])  {

        Stack<Integer> s = new Stack<>();

        for (int i=0; i<stocks.length; i++) {

            while(!s.isEmpty() && stocks[i] > stocks[s.peek()]) {
                s.pop();
            }


            if(s.isEmpty()) {
                span[i] = i+1;
            } else {
                span[i] = i - s.peek();
            }

            s.push(i);
        }
    }


    public static void main(String agrs[]) {

        int stocks[] = {100,80,60,70,60,85,100};

        int span[] = new int[stocks.length];



        span(stocks, span);


        for(int i=0; i<span.length; i++) {
            System.out.print(span[i] + " ");
        }

    }
    
}
