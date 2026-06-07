package Array;
// import java.util.*;

public class Sorting {

    public static void bubbleSort(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int nums[]) {
        for (int j = 0; j < nums.length; j++) {
            int samllest = j;
            for (int i = j+1; i < nums.length-1; i++) {
                if (nums[samllest] > nums[i]) {
                    samllest = i;
                }
            }

            int temp = nums[samllest];
            nums[samllest] = nums[j];
            nums[j] = temp;
        }
    }


    public static void insertionSort(int nums[]) {
        for(int i=1; i<nums.length; i++ ){
            int key = nums[i];
            int j = i-1;

            while(j >= 0 && key < nums[j]) {
                nums[j+1] = nums[j];
                j--;
            }

            nums[j+1] = key;
        }
    }


    public static void countSort(int nums[]) {
        int largest = Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++) {
            largest = Math.max(largest, nums[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0; i<nums.length; i++) {
            count[nums[i]]++;
        }

        int j=0;
        for(int i=0; i<count.length; i++) {
            while(count[i] > 0) {
                nums[j] = i;
                j++;
                count[i]--;
            }            
        }
    }

    public static void main(String args[]) {
        int nums[] = { 7, 5, 6, 2, 1, 4 };

        countSort(nums);

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
