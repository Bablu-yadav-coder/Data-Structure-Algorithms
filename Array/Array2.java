package Array;

import java.util.*;

public class Array2 {

    // brute force method for MaxSum of subArray
    public static void subArraySum(int arr[]) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int currSum = 0;
                for (int k = i; k <= j; k++) {
                    currSum += arr[k];
                }
                max = Math.max(max, currSum);
            }
        }

        System.out.print("Maximum of subArray sum : " + max);

    }

    // prefix array for subarray sum

    public static void subArray(int arr[]) {
        int max = Integer.MIN_VALUE;
        int currSum = 0;
        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                currSum = i == 0 ? prefix[i] : prefix[j] - prefix[i - 1];

                max = Math.max(max, currSum);
            }
        }

        System.out.println("Max of subArray sum : " + max);
    }

    public static void kadanes(int numbers[]) {
        int currSum = numbers[0];
        int max = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            currSum += numbers[i];

            max = Math.max(max, currSum);

            if (currSum < 0) {
                currSum = 0;
            }

        }
        System.out.println("Max of subArray sum : " + max);
    }

    // trapping rain water

    public static int tappedWater(int height[], int width) {

        if (height.length <= 2) {
            return -1;
        }

        int n = height.length;
        int leftMax[] = new int[n];
        int rightMax[] = new int[n];

        // calculate left boundary

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        // right boundary
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int trappedWater = 0;
        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftMax[i], rightMax[i]);

            trappedWater += waterLevel - height[i] * width;
        }

        return trappedWater;
    }

    public static void print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    // buy and sell stock

    public static void buyAndSell(int prices[]) {

        int buy = Integer.MAX_VALUE;
        int maxProfit = 0;
        int day = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] > buy) {
                int profit = prices[i] - buy;
                if (profit > maxProfit) {
                    day = i;
                    maxProfit = profit;
                }

            } else {
                buy = prices[i];
            }
        }

        System.out.println("Maximum profit is : " + maxProfit);
        System.out.println("Maximum profit will be on day : " + (day + 1));
    }

    public static void searchElement(int arr[], int target) {
        int min = findMin(arr);

        if (arr[min] == target) {
            System.out.println("element found at index" + min);
            return;
        } else if (target > arr[min] && target <= arr[arr.length - 1]) {
            search(arr, min + 1, arr.length - 1, target);
        } else {
            search(arr, 0, min - 1, target);
        }
    }

    public static void search(int arr[], int start, int end, int target) {
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == target) {
                System.out.println("element found at index : " + mid);
                return;
            } else if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    }

    public static int findMin(int arr[]) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] > arr[mid + 1] && arr[mid] > arr[mid - 1]) {
                return mid + 1;
            } else if (arr[start] > arr[end] && arr[mid] > arr[end]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }

    /// three sum problems

    public static void threeSum(int nums[]) {
        Arrays.sort(nums);
        
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {

            int j = i + 1;
            int k = nums.length - 1;

            if( i > 0 && nums[i] == nums[i+1]) continue;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];

                if (sum == 0) {

                    ans.add(Arrays.asList(nums[i], nums[j],nums[k]));

                    while (j < k && nums[j] == nums[j + 1])
                        j++;
                    while (k > j && nums[k] == nums[k - 1])
                        k--;


                    j++;
                    k--;

                } else if (sum < 0) {
                    j++;
                } else {
                    k--;
                }
            }

        }

        System.out.println(ans);
    }

    public static void main(String args[]) {
        int prices[] = { -1, 0, 1, 2, -1, -4 };

        threeSum(prices);

    }
}
