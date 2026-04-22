import java.util.*;

public class NQueen {

    int N;

    // Check if safe to place queen
    boolean isSafe(int board[][], int row, int col) {

        // Check left row
        for(int i = 0; i < col; i++) {
            if(board[row][i] == 1)
                return false;
        }

        // Upper diagonal
        for(int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if(board[i][j] == 1)
                return false;
        }

        // Lower diagonal
        for(int i = row, j = col; i < N && j >= 0; i++, j--) {
            if(board[i][j] == 1)
                return false;
        }

        return true;
    }

    // Solve using backtracking
    boolean solve(int board[][], int col) {

        if(col >= N)
            return true;

        for(int i = 0; i < N; i++) {

            if(isSafe(board, i, col)) {

                board[i][col] = 1;

                if(solve(board, col + 1))
                    return true;

                // backtrack
                board[i][col] = 0;
            }
        }

        return false;
    }

    void printSolution(int board[][]) {
        System.out.println("Solution:");
        for(int i = 0; i < N; i++) {
            for(int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int board[][] = new int[n][n];

        NQueen obj = new NQueen();
        obj.N = n;

        if(obj.solve(board, 0)) {
            obj.printSolution(board);
        } else {
            System.out.println("No solution exists");
        }

        sc.close();
    }
}
