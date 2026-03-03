public class InsertionSortStepCount {

    public static void insertionSort(int arr[]) {
        int n = arr.length;
        int steps = 0;

        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                steps++;      
                arr[j + 1] = arr[j];
                j--;
            }

            if (j >= 0) {
                steps++;      
            }

            arr[j + 1] = key;
        }

        System.out.println("Total Steps: " + steps);
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9,10};  
        insertionSort(arr);

        System.out.print("Sorted Array: ");
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}