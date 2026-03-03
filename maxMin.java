// import java.util.*;

// /**iterative */
// public class maxMin {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Enter you size of arr:");
//         int n = sc.nextInt();

//         System.out.println("Enter arr element: ");
//         int arr[] = new int[n];

//         for(int i = 0; i < n; i++){
//             arr[i] = sc.nextInt();
//         }

//         int max = arr[0];
//         int min = arr[0];
//         int steps = 0;

//         for(int i = 0; i < arr.length-1; i++){
//             steps++;
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//             steps++;
//             if(arr[i] < min){
//                 min = arr[i];
//             }
//         }
//         System.out.println("Maxium element: "+max);
//         System.out.println("Minimum element: "+min);
//         System.out.println("Toltal steps: "+ steps);

//     }
// }



/**using divide and conquer */
import java.util.Scanner;

public class maxMin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int min, max;
        int steps = 0;
        int i;

        if (n % 2 == 0) {
            steps++;
            if (arr[0] < arr[1]) {
                min = arr[0];
                max = arr[1];
            } else {
                min = arr[1];
                max = arr[0];
            }
            i = 2;
        } 
        else { 
            min = max = arr[0];
            i = 1;
        }

       
        while (i < n - 1) {

            steps++; 

            int localMin, localMax;

            if (arr[i] < arr[i + 1]) {
                localMin = arr[i];
                localMax = arr[i + 1];
            } else {
                localMin = arr[i + 1];
                localMax = arr[i];
            }

            steps++;
            if (localMin < min) {
                min = localMin;
            }

            steps++;
            if (localMax > max) {
                max = localMax;
            }

            i += 2;
        }

        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);
        System.out.println("Total Steps (comparisons): " + steps);

        sc.close();
    }
}