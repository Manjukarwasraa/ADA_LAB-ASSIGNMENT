import java.util.*;

public class BinarySearchRecurrsive {

    static int steps = 0;

    public static int binarySearch(int arr[], int low, int high, int key) {
        steps++;

        if (low > high) {
            return -1;
        }

        if(low==high){
            if(arr[low]==key){
                return low;
            }
            else{
                System.out.println("There is only one element");
                return -1;
            }
        }
        int mid = low + (high - low) / 2;

        if (arr[mid] == key) {
            return mid;
        }
        else if (arr[mid] > key) {
            return binarySearch(arr, low, mid - 1, key);
        }
        else {
            return binarySearch(arr, mid + 1, high, key);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();

        System.out.println("Enter arr element: ");
        int arr[] = new int[n];
        for(int i = 0; i <+ n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter key: ");
        int key = sc.nextInt();

        int result = binarySearch(arr, 0, arr.length - 1, key);

        if (result != -1)
            System.out.println("Element found at index: " + result);
        else
            System.out.println("Element not found");

        System.out.println("Total Steps: " + steps);
    }
}