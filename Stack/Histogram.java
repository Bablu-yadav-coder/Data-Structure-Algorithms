package Stack;

import java.util.Stack;

public class Histogram {

    public static void nextSmallerRight(int height[], int minLeft[]) {

        Stack<Integer> s = new Stack<>();

        for (int i = height.length - 1; i >= 0; i--) {
            int curr = height[i];

            while (!s.isEmpty() && curr < height[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                minLeft[i] = height.length;
            } else {
                minLeft[i] = s.peek();
            }

            s.push(i);
        }
    }

    public static void nextSmallerLeft(int height[], int minLeft[]) {

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < height.length; i++) {

            int curr = height[i];

            while (!s.isEmpty() && curr < height[s.peek()]) {
                s.pop();
            }

            if (s.isEmpty()) {
                minLeft[i] = -1;
            } else {
                minLeft[i] = s.peek();
            }

            s.push(i);
        }

    }

    public static int histogram(int height[]) {

        int minRight[] = new int[height.length];
        int minLeft[] = new int[height.length];

        nextSmallerLeft(height, minLeft);
        nextSmallerRight(height, minRight);

        int maxArea = 0;

        for (int i = 0; i < height.length; i++) {
            int h = height[i];
            int width = minRight[i] - minLeft[i] - 1;

            int area = h * width;

            System.out.println(area);

            maxArea = Math.max(maxArea, area);

        }

        return maxArea;
    }

    /// more opytimized approach
    ///
    ///

    public static int optimizedHistogram(int heights[]) {

        Stack<Integer> s = new Stack<>();

        int maxArea = 0;

        for (int i = 0; i <= heights.length; i++) {

            int currHeight = heights.length == i ? 0 :  heights[i];

            while (!s.isEmpty() && currHeight <= heights[s.peek()]) {
                int height = heights[s.pop()];

                int width =s.isEmpty() ? i : i - s.peek() - 1;

                int area = height * width;

                maxArea = Math.max(maxArea, area);
            }

            s.push(i);

        }

        System.out.println("Maximum rectangle of histogram : " + maxArea);
        return maxArea;
    }

    public static void main(String[] arsg) {

        int height[] = { 1, 1, 1, };

        int maxHistogram = optimizedHistogram(height);

        System.out.println("Maximum area of hitogram : " + maxHistogram);

    }
}
