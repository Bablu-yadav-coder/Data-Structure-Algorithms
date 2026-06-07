package Sorting;

public class BubbleSort {

    public static void print(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void bubbleSort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            int smallest = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[smallest]) {

                    int temp = arr[smallest];
                    arr[smallest] = arr[j];
                    arr[j] = temp;
                
                }
            }
        }
    }

    public static void main(String args[]) {

        int arr[] = { 1, 2, 5, 6, 8, 3, 4 };

        selectionSort(arr);

        print(arr);

    }
}
