import java.util.Scanner;

public class Hello {

    public static void reverseString(String str) {

        StringBuilder newStr = new StringBuilder("");

        for (int i = str.length() - 1; i >= 0; i--) {

            char ch = str.charAt(i);
            newStr.append(ch);
        }

        System.out.println("Reversed string : " + newStr);
    }

    public static boolean isPalindrome(String str) {

        int i = 0;
        int ei = str.length() - 1;

        while (i <= ei) {

            if (str.charAt(i) != str.charAt(ei)) {
                System.out.println("String is not palindrome");
                return false;
            }

            i++;
            ei--;
        }

        System.out.println("String is palindrome");

        return true;

    }

    public static void reversedHalfPyramid(int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int k = 0; k < n - i; k++) {
                System.out.print("*");
            }

            System.out.println();
        }

        System.out.println();
    }

    public static void linearSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {

                System.out.println("elenmentest found at infex : " + i);
                return;
            }
        }

        System.out.println("Element not found");
    }

    public static void binarySearch(int arr[], int target) {

        int si = 0;
        int ei = arr.length - 1;

        while (si <= ei) {

            int mid = si + (ei - si) / 2;

            if (arr[mid] == target) {

                System.out.println("elenmentest found at infex : " + mid);

                return;
            } else if (arr[mid] > target) {
                ei = mid - 1;

            } else {
                si = mid + 1;
            }
        }

    }

    public static void reverse(int arr[]) {

        for (int i = 0; i < arr.length / 2; i++) {

            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void subArray(int arr[]) {

        int maxSum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                int currSum = 0;
                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k] + "  ");
                    currSum += arr[k];
                }

                maxSum = Math.max(maxSum, currSum);

                System.out.println();

            }

            System.out.println("maximum subarray sum is + " + maxSum);

        }

    }

    public static void kadanse(int arr[]) {

        int currSum = arr[0];
        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {

            currSum += arr[i];

            max = Math.max(max, currSum);

            if (currSum < 0) {
                currSum = 0;
            }
        }

        System.out.println("maximum subarray sum is :  " + max);

    }

    public static void trappedWater(int height[]) {

        int left = 0, right = height.length - 1;

        int leftMax = height[0];
        int rightMax = height[height.length - 1];

        int ans = 0;

        while (left < right) {

            if (leftMax < rightMax) {
                ans += leftMax - height[left];

                left++;
            } else {

                ans += rightMax - height[right];
                right--;
            }

            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);
        }
        System.out.println("total trappedWater : " + ans);

    }

    // find smallest element in sorted roated array

    public static int findSmallest(int arr[]) {

        int si = 0;
        int ei = arr.length - 1;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;

            if (arr[mid - 1] > arr[mid] && arr[mid] < arr[mid + 1]) {

                System.out.println("smllest element is at index : " + mid);
                return mid;

            } else if (arr[mid] > arr[si] && arr[mid] > arr[ei]) {

                si = mid + 1;

            } else {

                ei = mid - 1;

            }
        }

        return -1;

    }

    public static void searchInRotatedArray(int arr[], int target) {

        int min = findSmallest(arr);

        int si = 0, ei = arr.length - 1;

        if (arr[min] < target && arr[si] <= target) {
            binarySearch(arr, si, min - 1, target);
        } else {
            binarySearch(arr, min, ei, target);
        }

    }

    public static void binarySearch(int arr[], int start, int end, int target) {
        int si = start;
        int ei = end;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;

            if (arr[mid] == target) {
                System.out.println("Elemnent found at index : " + mid);
                return;
            } else if (arr[mid] < target) {

                si = mid + 1;
            } else {
                ei = mid - 1;
            }

        }

    }

    public static void main(String agrs[]) {

        int arr[] = { 2, 3, 4, 5, 6, 7, 0, 1 };
        searchInRotatedArray(arr, 6);

    }
}
