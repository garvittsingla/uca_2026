/*
Problem: Pac-Man Escape

Given an R x C grid containing:
    'P' -> Pac-Man's starting position
    'E' -> Endpoint
    '.' -> Empty cell
    '#' -> Wall
    'R', 'B', 'G', 'Y' -> Stationary ghosts

Task:
Determine whether Pac-Man can safely reach the endpoint 'E'.

Rules:
1. Pac-Man can move Up, Down, Left, or Right.
2. He cannot enter walls ('#') or cells occupied by ghosts.
3. Any cell directly adjacent (up, down, left, or right)
   to a ghost is unsafe.
4. Both the starting position 'P' and endpoint 'E'
   must be safe.
5. The grid contains exactly one 'P' and one 'E'.

Input:
- First line contains two integers R and C.
- Next R lines contain the grid.

Output:
- Print "YES" if Pac-Man can safely reach 'E'.
- Otherwise, print "NO".

Constraints:
1 <= R, C <= 100
At most 4 ghosts are present.

Example 1:
Input:
3 3
P.R
##.
..E

Output:
NO

Example 2:
Input:
3 3
P..
.#.
..E

Output:
YES

Time Complexity: O(R * C)
Space Complexity: O(R * C)
*/
import java.util.*;
public class pacMan{
    static int[][] dirs = {{0,-1},{-1,0},{1,0},{0,1}};
    public static void markUnsafe(String[] grid, boolean[][] visited){
        int m = grid.length;
        int n = grid[0].length();

       for(int  i = 0 ; i <m ; i++){
           for(int j = 0 ; j < n ; j++){
               char ch = grid[i].charAt(j);
              
               if (ch == 'R' || ch == 'G' || ch == 'B' || ch == 'Y') {
                   visited[i][j] = true;
       
                   for (int[] it : dirs) {
                       int dr = i + it[0];
                       int dc = j + it[1];
       
                       if (dr < 0 || dc < 0 || dr >= m || dc >= n)
                           continue;
       
                       visited[dr][dc] = true;
                   }
               }
           }
       }
        
    }

    public static boolean dfs(String[] grid,boolean[][] visited,int r,int c){
        int m = grid.length;
        int n = grid[0].length();
        if(grid[r].charAt(c) == 'E'){
            return true;
        }
        visited[r][c] = true;

        for(int[] it:dirs){
            int dr = r+it[0];
            int dc = c+it[1];

            if(dr < 0||dc <0 || dr >=m||dc >=n|| visited[dr][dc]||(grid[dr].charAt(dc)!= '.' && grid[dr].charAt(dc)!= 'E' )) continue;

            if(dfs(grid,visited,dr,dc)) return true;
        }

        return false;
    }
    public static boolean canPacmanEscape(int m, int n, String[] grid) {
        boolean[][] visited = new boolean[m][n];
        markUnsafe(grid, visited);

        int r = 0;
        int c = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(grid[i].charAt(j)=='P'){
                    r = i;
                    c = j;
                    break;
                }
            }
        }
        
        return dfs(grid,visited,r,c);
    }
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {
            int R = sc.nextInt();
            int C = sc.nextInt();
            String[] grid = new String[R];
            for (int i = 0; i < R; i++) {
                grid[i] = sc.next();
            }
            if (canPacmanEscape(R, C, grid)) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}