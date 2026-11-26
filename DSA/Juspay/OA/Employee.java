import java.util.*;

public class Employee {

    public static List<Integer> solve(int n, int[][] arr) {

       return new ArrayList<Integer>();
    }

    public static void main(String[] args) {
        int[][][] tests = {
            // TEST CASE 1: Chain of non-compliant employees
            {
                {2, 1},
                {3, 1},
                {4, 0},
                {-1, 0}
            },
            // TEST CASE 2: Multiple branches
            {
                {2, 1},
                {-1, 0},
                {2, 0},
                {2, 1},
                {3, 1}
            },
            // TEST CASE 3: All compliant (nobody can be removed)
            {
                {-1, 0},
                {1, 0},
                {2, 0}
            },
            // TEST CASE 4: Non-compliant boss blocked by a compliant child
            {
                {-1, 0},
                {1, 1},
                {1, 1},
                {2, 0}
            },
            // TEST CASE 5: Edge case — CEO is non-compliant with no compliant children
            {
                {-1, 1},
                {1, 1},
                {1, 1}
            }
        };

        List<List<Integer>> expected = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(1, 4, 5),
            Collections.emptyList(),
            Arrays.asList(3),
            Arrays.asList(1, 2, 3)
        );

        for (int tc = 0; tc < tests.length; tc++) {
            int n = tests[tc].length;
            List<Integer> result = solve(n, tests[tc]);

            System.out.print("Test Case " + (tc + 1) + ": ");
            if (result.equals(expected.get(tc))) {
                System.out.println("PASS");
            } else {
                System.out.println("FAIL");
                System.out.println("Expected: " + (expected.get(tc).isEmpty() ? "empty" : expected.get(tc)));
                System.out.println("Got:      " + (result.isEmpty() ? "empty" : result));
            }
            System.out.println("-----------------------------");
        }
    }
}