import java.util.*;

/**
 * Problem: Tree Edge Updates (by Node Endpoints) & Any-to-Any Path Queries
 * 
 * You are given an undirected weighted tree with n nodes (numbered 1 to n)
 * and n - 1 edges. You need to process q queries of two types:
 * 
 * Type 1: [1, u, v, newWeight] -> Update the cost of the direct edge between node u and node v to newWeight.
 * Type 2: [2, u, v]            -> Find the sum of edge costs on the unique simple path between node u and node v.
 * 
 * Constraints:
 * 1 <= n, q <= 100,000
 * 1 <= edge weight <= 10^9
 * For Type 1 queries, (u, v) is guaranteed to be an existing edge in the tree.
 */
public class TreeEdge {

    /**
     * TODO: Implement this method to process all queries on the tree.
     * 
     * @param n       Number of nodes (1 to n).
     * @param edges   2D array of size (n - 1) x 3, where edges[i] = {u, v, weight} (1-indexed nodes).
     * @param queries 2D array of queries:
     *                - Type 1: {1, u, v, newWeight} (direct edge endpoints u and v)
     *                - Type 2: {2, u, v}            (any two nodes u and v)
     * @return A list of answers for all Type 2 queries in order.
     */
    public static List<Long> processQueries(int n, int[][] edges, int[][] queries) {
        List<Long> results = new ArrayList<>();
        
        // Write your solution here!
        
        return results;
    }

    // =========================================================================
    // DRIVER CODE & TEST CASES (Do not modify below this line to run tests)
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("Running test cases for Tree Edge Updates (by Endpoints) & Path Queries...\n");

        int passed = 0;
        int total = 4;

        // Test Case 1: Branching Tree with Endpoint Edge Updates
        // Tree:
        //      1
        //     / \
        //   (5) (3)
        //   /     \
        //  2       3
        //         / \
        //       (2) (4)
        //       /     \
        //      4       5
        int n1 = 5;
        int[][] edges1 = {
            {1, 2, 5},
            {1, 3, 3},
            {3, 4, 2},
            {3, 5, 4}
        };
        int[][] queries1 = {
            {2, 4, 5},        // Path 4-3-5 = 2 + 4 = 6
            {2, 2, 4},        // Path 2-1-3-4 = 5 + 3 + 2 = 10
            {1, 3, 1, 10},    // Update edge (3, 1) [given in reverse order of input] from 3 to 10
            {2, 2, 4},        // Path 2-1-3-4 = 5 + 10 + 2 = 17
            {2, 4, 5},        // Path 4-3-5 = 2 + 4 = 6 (unaffected)
            {1, 3, 4, 7},     // Update edge (3, 4) from 2 to 7
            {2, 4, 5},        // Path 4-3-5 = 7 + 4 = 11
            {2, 3, 3}         // Same node = 0
        };
        List<Long> expected1 = Arrays.asList(6L, 10L, 17L, 6L, 11L, 0L);
        if (runTest(1, n1, edges1, queries1, expected1)) passed++;

        // Test Case 2: Linear Chain Tree
        // 1 -(10)- 2 -(20)- 3 -(30)- 4
        int n2 = 4;
        int[][] edges2 = {
            {1, 2, 10},
            {2, 3, 20},
            {3, 4, 30}
        };
        int[][] queries2 = {
            {2, 2, 4},        // 20 + 30 = 50
            {2, 4, 1},        // 30 + 20 + 10 = 60
            {1, 3, 2, 5},     // Update edge (3, 2) from 20 to 5
            {2, 2, 4},        // 5 + 30 = 35
            {2, 1, 3}         // 10 + 5 = 15
        };
        List<Long> expected2 = Arrays.asList(50L, 60L, 35L, 15L);
        if (runTest(2, n2, edges2, queries2, expected2)) passed++;

        // Test Case 3: Single Node Tree
        int n3 = 1;
        int[][] edges3 = {};
        int[][] queries3 = {
            {2, 1, 1}
        };
        List<Long> expected3 = Arrays.asList(0L);
        if (runTest(3, n3, edges3, queries3, expected3)) passed++;

        // Test Case 4: Large Weights (64-bit long Overflow Check)
        int n4 = 3;
        int[][] edges4 = {
            {1, 2, 1_000_000_000},
            {1, 3, 1_000_000_000}
        };
        int[][] queries4 = {
            {2, 2, 3},                  // 2,000,000,000
            {1, 2, 1, 2_000_000_000},   // Update edge (2, 1) to 2,000,000,000
            {2, 2, 3}                   // 3,000,000,000
        };
        List<Long> expected4 = Arrays.asList(2_000_000_000L, 3_000_000_000L);
        if (runTest(4, n4, edges4, queries4, expected4)) passed++;

        System.out.println("=========================================");
        System.out.printf("Summary: %d / %d test cases passed.\n", passed, total);
        if (passed == total) {
            System.out.println("Congratulations! All tests passed!");
        } else {
            System.out.println("Keep trying! Review the failed test cases above.");
        }
    }

    private static boolean runTest(int testNum, int n, int[][] edges, int[][] queries, List<Long> expected) {
        int[][] edgesCopy = new int[edges.length][];
        for (int i = 0; i < edges.length; i++) edgesCopy[i] = Arrays.copyOf(edges[i], edges[i].length);
        int[][] queriesCopy = new int[queries.length][];
        for (int i = 0; i < queries.length; i++) queriesCopy[i] = Arrays.copyOf(queries[i], queries[i].length);

        long startTime = System.nanoTime();
        List<Long> actual = processQueries(n, edgesCopy, queriesCopy);
        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;

        boolean isPassed = expected.equals(actual);
        String status = isPassed ? "[PASS]" : "[FAIL]";

        System.out.printf("Test Case %d: %s (%.3f ms)\n", testNum, status, durationMs);
        if (!isPassed) {
            System.out.println("   Expected : " + expected);
            System.out.println("   Actual   : " + actual);
        }
        return isPassed;
    }
}