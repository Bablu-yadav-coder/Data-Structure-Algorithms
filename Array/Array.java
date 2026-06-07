
package Array;

public class Array {

    public static void kadanes(int arr[]) {

        int max = arr[0];
        int sum = arr[0];

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            max = Math.max(max, sum);

            if (sum < 0) {
                sum = 0;
            }

        }

        System.out.println("Max : " + max);

    }

    // trappring rain water wiht two pointer

    public static void trappedWater(int height[]) {
        int left = 0;
        int right = height.length - 1;

        int leftMax = 0;
        int rightMax = 0;

        int ans = 0;

        while (left <= right) {

            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if (leftMax < rightMax) {
                ans += leftMax - height[left];
                left++;

            } else {
                ans += rightMax - height[right];
                right--;

            }

        }

        System.out.println("Maximum trapped water : " + ans);

    }

    public static void buyAndSell(int prices[]) {

        int buy = prices[0];
        int max = 0;

        for (int i = 1; i < prices.length; i++) {

            int profit = prices[i] - buy;

            if (profit > 0) {
                max += profit;
            }

            buy = prices[i];

        }

        System.out.println("Profit is :" + max);

    }

  
    public static void main(String args[]) {

        int arr[] = { 7, 4, 5, 3, 6 };
        trappedWater(arr);

    }
}