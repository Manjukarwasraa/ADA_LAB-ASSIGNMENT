import java.util.*;

public class DFS {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int graph[][] = new int[n][n];

        System.out.println("Enter adjacency matrix:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter starting vertex: ");
        int start = sc.nextInt();

        boolean visited[] = new boolean[n];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        System.out.print("DFS Traversal: ");

        while(!stack.isEmpty()) {
            int node = stack.pop();

            if(!visited[node]) {
                System.out.print(node + " ");
                visited[node] = true;

                for(int i = n - 1; i >= 0; i--) {
                    if(graph[node][i] == 1 && !visited[i]) {
                        stack.push(i);
                    }
                }
            }
        }

        sc.close();
    }
}