import java.util.*;

class Edge {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }
}

public class BellManFord {

    static final int INF = 99999;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        Edge edges[] = new Edge[E];

        System.out.println("Enter edges (u v weight):");
        for(int i = 0; i < E; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            edges[i] = new Edge(u, v, w);
        }

        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();

        int dist[] = new int[V];

        // Initialize
        for(int i = 0; i < V; i++) {
            dist[i] = INF;
        }
        dist[src] = 0;

        // Relax edges V-1 times
        for(int i = 1; i <= V - 1; i++) {
            for(int j = 0; j < E; j++) {
                int u = edges[j].u;
                int v = edges[j].v;
                int w = edges[j].w;

                if(dist[u] != INF && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        // Check negative cycle
        boolean hasCycle = false;
        for(int j = 0; j < E; j++) {
            int u = edges[j].u;
            int v = edges[j].v;
            int w = edges[j].w;

            if(dist[u] != INF && dist[u] + w < dist[v]) {
                hasCycle = true;
                break;
            }
        }

        if(hasCycle) {
            System.out.println("Graph contains negative weight cycle");
        } else {
            System.out.println("Vertex\tDistance from Source");
            for(int i = 0; i < V; i++) {
                System.out.println(i + "\t" + dist[i]);
            }
        }

        sc.close();
    }
}
