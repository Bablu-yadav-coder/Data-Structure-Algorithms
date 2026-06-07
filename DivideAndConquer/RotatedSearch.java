package DivideAndConquer;

public class RotatedSearch {

    // using loops or recursion
    public static int min(int arr[]) {
        int si = 0;
        int ei = arr.length - 1;

        while (si <= ei) {
            int mid = si + (ei - si) / 2;

            if (arr[mid] > arr[mid - 1] && arr[mid + 1] < arr[mid]) {
                return mid + 1;
            } else if (arr[mid] > arr[si] && arr[si] > arr[ei]) {
                si = mid + 1;
            } else {
                ei = mid - 1;
            }

        }

        return -1;

    }

    public static int search(int arr[], int target) {

        int min = min(arr);

        if (target == arr[min]) {
            return min;
        } else if (target > arr[min] && target <= arr[arr.length - 1]) {
            return binarySearch(arr, target, min + 1, arr.length - 1);
        } else {
            return binarySearch(arr, target, 0, min - 1);
        }

    }

    public static int binarySearch(int arr[], int target, int si, int ei) {
        while (si <= ei) {
            int mid = (si + ei) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                ei = mid - 1;
            } else {
                si = mid + 1;
            }
        }

        return -1;
    }

    // using recursion

    public static int searchElement(int arr[], int target, int si, int ei) {
        if(si > ei) {
            return -1;
        }
        int mid = (si + ei) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        // largest element (on line 1)

        if (arr[si] <= arr[mid]) {
            if (arr[mid] >= target && target >= arr[si]) {
                return searchElement(arr, target, si, mid - 1);
            } else {
                return searchElement(arr, target, mid + 1, ei);
            }
        }

        // smallest element (on line 2)
        else {
            if (arr[mid] <= target && target <= arr[ei]) {
                return searchElement(arr, target, mid + 1, ei);
            } else {
                return searchElement(arr, target, si, mid - 1);
            }
        }
    }

    public static void main(String args[]) {
        int arr[] = { 4, 5, 6, 7, 0, 1, 2 };

        System.out.println(searchElement(arr, 0, 0, arr.length-1));
        System.out.println(search(arr, 0));
    }
}
