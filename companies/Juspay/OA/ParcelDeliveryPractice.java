import java.util.*;

/**
 * Problem: Parcel Delivery Optimization
 * 
 * Mike is a logistics manager at a parcel delivery company. There are n delivery stops,
 * each initially assigned a certain number of parcels represented by an array p.
 * Mike can choose exactly one permutation q of numbers from 1 to n, and update each stop:
 * p[i] = p[i] + q[i]
 * 
 * Task:
 * Find the maximum possible number of stops that can have the exact same parcel count
 * after adding the permutation q.
 * 
 * Constraints:
 * 1 <= n <= 200,000
 * 1 <= p[i] <= 10^9
 * 1 <= q[i] <= n (all q[i] are unique)
 */
public class ParcelDeliveryPractice {
    public static int maxEqualStops(int n, int[] p) {
        // Write your solution here!
        
        return 0;
    }

    // =========================================================================
    // DRIVER CODE & TEST CASES (Do not modify below this line to run tests)
    // =========================================================================

    public static void main(String[] args) {
        System.out.println("Running test cases for Parcel Delivery Optimization...\n");

        int passed = 0;
        int total = 5;

        // Test Case 1: Sample Input
        // Initial: [1, 1, 1, 1, 1, 2], n = 6
        // Explanation: Adding permutation [2, 3, 4, 5, 6, 1] gives [3, 4, 5, 6, 7, 3].
        // Two stops have 3 parcels. Max possible is 2.
        if (runTest(1, 6, new int[]{1, 1, 1, 1, 1, 2}, 2)) passed++;

        // Test Case 2: Strictly Decreasing Sequence
        // Initial: [5, 4, 3, 2, 1], n = 5
        // Explanation: Adding permutation [1, 2, 3, 4, 5] makes all elements equal to 6.
        if (runTest(2, 5, new int[]{5, 4, 3, 2, 1}, 5)) passed++;

        // Test Case 3: Single Element
        // Initial: [100], n = 1
        // Explanation: Only 1 stop exists, so max equal stops is 1.
        if (runTest(3, 1, new int[]{100}, 1)) passed++;

        // Test Case 4: Partial Match with Gap
        // Initial: [1, 3, 4, 10], n = 4
        // Explanation: Permutation [4, 2, 1, 3] gives [5, 5, 5, 13]. Three stops equal 5.
        if (runTest(4, 4, new int[]{1, 3, 4, 10}, 3)) passed++;

        // Test Case 5: Large Numbers & Duplicates
        // Initial: [1000000000, 999999999, 999999999, 999999997], n = 4
        // Explanation: Adding [1, 2, 3, 4] gives [1000000001, 1000000001, 1000000002, 1000000001].
        // Three stops equal 1,000,000,001.
        if (runTest(5, 4, new int[]{1000000000, 999999999, 999999999, 999999997}, 3)) passed++;

        System.out.println("=========================================");
        System.out.printf("Summary: %d / %d test cases passed.\n", passed, total);
        if (passed == total) {
            System.out.println("Congratulations! All tests passed!");
        } else {
            System.out.println("Keep trying! Review the failed test cases above.");
        }
    }

    private static boolean runTest(int testNum, int n, int[] p, int expected) {
        // Clone array to prevent input mutation side-effects in test display
        int[] pCopy = Arrays.copyOf(p, p.length);
        
        long startTime = System.nanoTime();
        int actual = maxEqualStops(n, pCopy);
        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;

        boolean isPassed = (actual == expected);
        String status = isPassed ? "[PASS]" : "[FAIL]";

        System.out.printf("Test Case %d: %s (%.3f ms)\n", testNum, status, durationMs);
        if (!isPassed) {
            System.out.println("   Input n  : " + n);
            System.out.println("   Input p  : " + Arrays.toString(p));
            System.out.println("   Expected : " + expected);
            System.out.println("   Actual   : " + actual);
        }
        return isPassed;
    }
}