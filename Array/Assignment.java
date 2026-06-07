package Array;

import java.util.*;

public class Assignment {

    public static boolean checkDuplicaate(int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }

    // search index in sorted roted array

    public static int findSmallest(int nums[]) {
        int smallest = 0;

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            if (nums[mid] > nums[mid + 1] && nums[mid] > nums[mid - 1]) {
                smallest = mid + 1;
                return smallest;

            } else if (nums[start] > nums[end] && nums[mid] > nums[end]) {
                start = mid + 1;

            } else {
                end = mid - 1;
            }

        }

        return -1;

    }

    public static int searchElement(int nums[], int target) {
        if(nums.length == 1) {
            return -1;
        } 

        int idx = findSmallest(nums);

        if (target == nums[idx]) {
            return idx;
        } else if (target > nums[nums.length-1] && target <= nums[idx - 1]) {
            return search(nums, 0, idx-1, target);
        } else {
            return search(nums, idx+1, nums.length-1, target);
        }

    }

    public static int search(int nums[], int start, int end, int target) {

        while (start <= end) {
            int mid = (start + end) / 2;

            if (target == nums[mid]) {
                return mid;
            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return -1;
    }


    // return all triplets from a array  where sum is equals to 0

    public static List<List<Integer>> threeSum(int nums[]) {

        List<List<Integer>> result = new ArrayList<List<Integer>>();

        for(int i=0; i<nums.length; i++) {
            for(int j=i+1; j<nums.length; j++ ) {
                for(int k=j+1; k<nums.length; k++) {
                    if(nums[i] + nums[j] + nums[k] == 0) {
                       List<Integer> triplet = new ArrayList<>();
                       triplet.add(nums[i]);
                       triplet.add(nums[j]);
                       triplet.add(nums[k]);
                       Collections.sort(triplet);

                       result.add(triplet);
                    }
                }
            }
        }
        result = new ArrayList<List<Integer>> (new LinkedHashSet<>(result)); 

        return result;
    }


    public static void twoSum(int nums[], int target) {

        Map<Integer, Integer> pairs = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            int num = nums[i];

            if(pairs.containsKey(target-num)) {
                System.out.println(  pairs.get(target-num)+ "," + i);
                return;
            }
            pairs.put(num ,i);
        }

        System.out.println("not found");
    }


    public static void main(String args[]) {
        int nums[] = { 2,7,11,15 };
        
        twoSum(nums, 18);
    }
}
