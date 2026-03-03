import java.util.*;

public class Mergesort {

    public void merge(int arr[], int low, int mid, int high){
        int i = low;
        int j = mid + 1;
        int k = low;

        int result[] = new int[arr.length];

        while(i <= mid && j <= high){
            if(arr[i] <= arr[j]){
                result[k++] = arr[i++];
            } else {
                result[k++] = arr[j++];
            }
        }

        while(i <= mid){
            result[k++] = arr[i++];
        }

        while(j <= high){
            result[k++] = arr[j++];
        }

        for(int x = low; x <= high; x++){
            arr[x] = result[x];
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

        System.out.println("Enter size of arr: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements of arr: ");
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