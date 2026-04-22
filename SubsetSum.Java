import java.util.*;

public class SubsetSum {

    static int n;
    static int set[];
    static int target;
    static boolean found = false;   

    static void printSolution(int sol[]) {
        System.out.print("{ ");
        for(int i = 0; i < n; i++) {
            if(sol[i] == 1) {
                System.out.print(set[i] + " ");
            }
        }
        System.out.println("}");
    }

    static void findSubsets(int i, int sum, int sol[]) {

        if(sum == target) {
            printSolution(sol);
            found = true;
            return;
        }

        if(i == n || sum > target) {
            return;
        }

        sol[i] = 1;
        findSubsets(i + 1, sum + set[i], sol);

        sol[i] = 0;
        findSubsets(i + 1, sum, sol);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        set = new int[n];
        int sol[] = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++) {
            set[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        target = sc.nextInt();

        System.out.println("Subsets with given sum:");

        findSubsets(0, 0, sol);

        if(!found) {
            System.out.println("No subset found");
        }

        sc.close();
    }
}