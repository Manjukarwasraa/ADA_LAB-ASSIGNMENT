import java.util.*;

public class Knapsack01 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int weight[] = new int[n];
        int value[] = new int[n];

        System.out.println("Enter weights:");
        for(int i = 0; i < n; i++) {
            weight[i] = sc.nextInt();
        }

        System.out.println("Enter values:");
        for(int i = 0; i < n; i++) {
            value[i] = sc.nextInt();
        }

        System.out.print("Enter capacity: ");
        int W = sc.nextInt();

        int dp[][] = new int[n + 1][W + 1];

        // Build DP table
        for(int i = 0; i <= n; i++) {
            for(int w = 0; w <= W; w++) {

                if(i == 0 || w == 0) {
                    dp[i][w] = 0;
                }
                else if(weight[i - 1] <= w) {
                    dp[i][w] = Math.max(
                        value[i - 1] + dp[i - 1][w - weight[i - 1]],
                        dp[i - 1][w]
                    );
                }
                else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        System.out.println("Maximum Profit: " + dp[n][W]);

        // 🔹 Find selected items (vector)
        int w = W;
        int selected[] = new int[n];

        for(int i = n; i > 0; i--) {
            if(dp[i][w] != dp[i - 1][w]) {
                selected[i - 1] = 1;
                w -= weight[i - 1];
            } else {
                selected[i - 1] = 0;
            }
        }

        System.out.println("Selected Items Vector:");
        for(int i = 0; i < n; i++) {
            System.out.print(selected[i] + " ");
        }

        sc.close();
    }
}
