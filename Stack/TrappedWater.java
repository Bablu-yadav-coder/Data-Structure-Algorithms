package Stack;

import java.util.Stack;

public class TrappedWater {

    // calculate left right maxmimum or greater ele

    public static void rightGreater(int height[], int maxRight[]) {

        Stack<Integer> s = new Stack<>();
        
        maxRight[height.length-1] = height[height.length-1];


        for (int i = height.length - 1; i >= 1; i--) {

            while (!s.isEmpty() && height[i] > height[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                maxRight[i] = i;
            } else {
                maxRight[i] = s.peek();
            }

            s.push(i);

        }
    }

    public static void leftGreater(int height[], int maxLeft[]) {

        Stack<Integer> s = new Stack<>();

        maxLeft[0] = height[0];

        for (int i = 1; i < height.length; i++) {

            while (!s.isEmpty() && height[i] > height[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                maxLeft[i] = i;
            } else {
                maxLeft[i] = s.peek();
            }

            s.push(i);
        }

    }




    public static int trappedWater(int height[]) {

        Stack<Integer> s = new Stack<>();
        int trappedWater = 0;

        for(int i=0; i<height.length; i++) {


            while(!s.isEmpty() && height[i] > height[s.peek()]) {



                int top = s.pop();  // middle bar where rain water trapped

                if(s.isEmpty()) break;

                // i -> right height index and s.peek() store left height index 

                int width = i - s.peek() - 1;

                System.out.println(width);

                // height[top] this is middle bar where trapped water is calculating

                int waterLevel = Math.min(height[i], height[s.peek()])  - height[top];

                trappedWater += waterLevel * width;


            }

            s.push(i);


        }


        return trappedWater;

    }





    public static void main(String ahrs[]) {

        int height[] = { 1,2,3,4};

       int trappedWater = trappedWater(height);


       System.out.println("Maximum area of trapped water : "+  trappedWater);
    }
}
