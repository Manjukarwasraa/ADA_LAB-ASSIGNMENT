import java.util.*;

public class Mergesort {

    public void merge(int arr[], int low, int mid, int high){

        int i = low;
        int j = mid + 1;
        int k = 0;

        int temp[] = new int[high - low + 1];

        while(i <= mid && j <= high){
            if(arr[i] <= arr[j]){
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while(i <= mid){
            temp[k++] = arr[i++];
        }

        while(j <= high){
            temp[k++] = arr[j++];
        }

        // Copy back to original array
        for(int x = 0; x < temp.length; x++){
            arr[low + x] = temp[x];
        }
    }

    public void mergeSort(int arr[], int low, int high){
        if(low < high){
            int mid = (low + high) / 2;

            mergeSort(arr, low, mid);
            mergeSort(arr, mid + 1, high);

            merge(arr, low, mid, high);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        Mergesort obj = new Mergesort();
        obj.mergeSort(arr, 0, n - 1);

        System.out.println("Sorted array:");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}