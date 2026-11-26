/*
Problem: Minimize Maximum Security Key on Path

Given a directed, weighted graph with:
    V -> Number of vertices
    E -> Number of edges
    (x, y, w) -> Directed edge from x to y with weight w
    u -> Source vertex
    v -> Destination vertex

Task:
Find a path from source u to destination v such that the
maximum edge weight along the path is minimized.

Rules:
1. The graph is directed.
2. Each edge has a non-negative security key value (weight).
3. The cost of a path is the maximum edge weight on that path.
4. Find the path with the minimum possible cost.
5. If no path exists from u to v, return -1.
6. If u == v, return 0.

Input:
- First line contains V and E.
- Next E lines contain x, y, w representing a directed edge
  from x to y with weight w.
- Last line contains source u and destination v.

Output:
- Print the minimum possible maximum edge weight along a path.
- Print -1 if no path exists.

Constraints:
1 <= V <= 1000
0 <= E <= 5000
1 <= x, y, u, v <= V
0 <= w <= 10^9

Example 1:
Input:
4 4
1 2 10
2 4 20
1 3 15
3 4 12
1 4

Output:
15

Explanation:
Path 1 -> 2 -> 4 has weights [10, 20], maximum = 20.
Path 1 -> 3 -> 4 has weights [15, 12], maximum = 15.
The minimum possible maximum is 15.

Example 2:
Input:
3 1
1 2 5
1 3

Output:
-1

Approach Hint:
Use a modified Dijkstra's algorithm with a min-priority queue.
For each vertex, maintain the minimum possible maximum edge
weight needed to reach it.

Relaxation:
newCost = max(currentCost, edgeWeight)

If newCost is smaller than the recorded cost for the
neighbor, update its cost and push it into the priority queue.

Topics:
Graphs, Dijkstra's Algorithm, Priority Queue, Shortest Path Variants

Time Complexity: O((V + E) log V)
Space Complexity: O(V + E)
*/
import java.util.*;
import java.io.*;

public class minimizeSecurity {
    public static class Edge {
        int from;
        int to;
        int weight;
        
        public Edge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public static int minimizeMaxSecurityKey(int V, int E, List<Edge> edges, int u, int v) {
        if(u == v) return 0;
        List<List<Edge>> adj = new ArrayList<>();
        
        for (int i = 0; i <= V; i++) {
            adj.add(new ArrayList<>());
        }

        for (Edge edge : edges) {
            adj.get(edge.from).add(edge);
        }

        int[] dist = new int[V + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[u] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, u});

        while (!pq.isEmpty()) {

            int[] current = pq.poll();

            int cost = current[0];
            int node = current[1];

            if (cost > dist[node]) continue;

            if (node == v) return cost;

            for (Edge edge : adj.get(node)) {

                int neighbor = edge.to;
                int weight = edge.weight;

                int newCost = Math.max(cost, weight);

                if (newCost < dist[neighbor]) {
                    dist[neighbor] = newCost;
                    pq.offer(new int[]{newCost, neighbor});
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String line = reader.readLine();
        if (line == null) return;
        String[] parts = line.trim().split("\\s+");
        int V = Integer.parseInt(parts[0]);
        int E = Integer.parseInt(parts[1]);
        
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < E; i++) {
            line = reader.readLine();
            if (line == null) break;
            parts = line.trim().split("\\s+");
            int from = Integer.parseInt(parts[0]);
            int to = Integer.parseInt(parts[1]);
            int weight = Integer.parseInt(parts[2]);
            edges.add(new Edge(from, to, weight));
        }
        
        line = reader.readLine();
        if (line != null) {
            parts = line.trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            System.out.println(minimizeMaxSecurityKey(V, E, edges, u, v));
        }
    }
}