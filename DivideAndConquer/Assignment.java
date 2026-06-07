package DivideAndConquer;

import java.util.*;

public class Assignment {
    // merge sort on a string array

    public static void mergeSort(String strArr[], int si, int ei) {
        if(si >= ei) {
            return;
        }
        int mid = si+(ei-si)/2;

        mergeSort(strArr, si, mid);
        mergeSort(strArr, mid+1, ei);

        merge(strArr, si, ei, mid);
    }

    public static void merge(String strArr[], int si, int ei, int mid) {
        String temp[] = new String [ei-si+1];

        int i = si;
        int j = mid+1;
        int k = 0;

        while(i<= mid && j<= ei ) {
            if(strArr[i].compareTo(strArr[j]) < 0) {
                temp[k] = strArr[i];
                i++; 
            } else {
                temp[k] = strArr[j];
                j++;
            }

            k++;
        }

        while(i <= mid) {
            temp[k++] = strArr[i++];
        }

        while(j <= ei) {
            temp[k++] = strArr[j++];
        }

        for(i=si,k=0; k<temp.length; i++, k++) {
            strArr[i] = temp[k];
        }
    }




    // majority element

    public static void majority(int arr[]) {

        Arrays.sort(arr);

        System.out.println(arr[arr.length/2]);
    }


    public static void inversion(int arr[]) {
        int count = 0;
        for(int i=0; i<arr.length; i++) {
            for(int j=i+1; j<arr.length; j++) {
                if(arr[i] > arr[j]) {
                    count++;
                }
            }
        }

        System.out.println(count);
    }

    public static void inversionCount(int arr[], int si, int  ei) {
        if(si >= ei) {
            return;
        }

        int mid = (si + ei)/2;

        inversionCount(arr, si, mid);
        inversionCount(arr, mid+1, ei);
        int c = count(arr, si, mid, ei);

        System.out.println(c);

    }

    public static int count(int arr[], int si, int mid, int ei) {
        int i = si;
        int j = mid+1;

        int count = 0;

        while(i <= mid && j <= ei) {
            if(arr[i] < arr[j]) {
                count++;
                 i++;
            } else {
                 j++;
            }
           
           
        }

        return count;
    }

    
    
    public static void main(String args[]) {
        // String strArr[] = {"mango", "grapes", "papaya", "apple", "litchy", "jackfruit"};

        // mergeSort(strArr, 0, strArr.length-1);

        // for(int i=0; i<strArr.length; i++) {
        //     System.out.print(strArr[i] + ", ");
        // }

        int arr[] = {2,2,2,2};
                // {1,1,1,3,3,2,2,2,2,2,}
        inversionCount(arr,0,arr.length-1);;
    }
}
