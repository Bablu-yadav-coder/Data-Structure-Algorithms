package DivideAndConquer;

public class inversion {

    public static int inversionCount(int arr[], int si, int ei) {
        int invCount = 0;
        if(si >= ei) {
            return 0;
        }

        int mid = (si + ei) / 2;

        invCount = inversionCount(arr, si, mid);
        invCount += inversionCount(arr, mid+1, ei);
        invCount += mergeAndCount(arr, si, ei ,mid);
        
        return invCount;
    }

    public static int mergeAndCount(int arr[], int si, int ei, int mid) {
        int temp[] = new int[ei-si+1];
        int i=si, j=mid, k=0;
        int invCount = 0;

        while(i < mid && j <= ei) {
            if(arr[i] <= arr[j]) {
                temp[k] = arr[i++];
            } else {
                temp[k] = arr[j++];
                
                invCount += (mid-i);
            }
            k++;
        }

        while(i < mid) {
            temp[k++] = arr[i++];
        }

        while(j <= ei) {
            temp[k++] = arr[j++];
        }

        for(k=0, i=si; k<temp.length; k++,i++) {
            arr[i] = temp[k];
        }

        return invCount;
    }

     public static void main(String args[]) {

        int arr[] = {5,5,5,5};
        System.out.println(inversionCount(arr, 0, arr.length-1));

        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        };

     }
}