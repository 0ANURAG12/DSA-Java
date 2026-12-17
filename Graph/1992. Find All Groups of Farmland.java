/**
- Problem: 1992. Find All Groups of Farmland
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/find-all-groups-of-farmland/
 *
- Approach 1: Depth-First Search (DFS) — Connected Component Bounds
- 1. Top-Left Discovery:
-    - Because we iterate row by row (`i = 0..n-1`) and column by column (`j = 0..m-1`), the
-      first `1` we encounter in any unvisited rectangular group is guaranteed to be its
-      top-left corner `(i, j)`.
- 2. DFS Traversal & Bottom-Right Tracking:
-    - Launch a 4-directional DFS from `(i, j)` and mark visited farmland cells as `0` in-place
-      to avoid revisiting them.
-    - Recursively track the maximum row and column reached (`ans[0] = max(ans[0], sub[0])`,
-      `ans[1] = max(ans[1], sub[1])`), which corresponds to the bottom-right corner `(r2, c2)`.
- 3. Record Coordinates: Add `{i, j, end[0], end[1]}` to the result list and convert to `int[][]`.
 *
- Time Complexity: O(M * N) — each cell in the `M x N` matrix is visited at most once.
- Space Complexity: O(M * N) — worst-case recursion call stack depth if the entire grid is farmland (`1`s), plus output list space.
 *
- Approach 2: Greedy Rectangular Expansion (Optimal O(1) Auxiliary Space)
- 1. Exploit the Rectangular Guarantee:
-    - Since all farmland groups are strictly rectangular and non-adjacent, once a top-left
-      corner `(i, j)` is found, we do not need recursion or a queue.
- 2. Find Boundaries Directly:
-    - Expand downward while `land[r + 1][j] == 1` to find the bottom row `r`.
-    - Expand rightward while `land[i][c + 1] == 1` to find the right column `c`.
- 3. Mark Visited & Store:
-    - Record `{i, j, r, c}` and clear the entire rectangle `[i..r][j..c]` to `0` in-place.
 *
- Time Complexity: O(M * N) — each cell is scanned once in the outer loop and cleared at most once inside its rectangle.
- Space Complexity: O(1) — auxiliary space excluding the output list (eliminates recursion stack overhead).
 */

class Solution {
    // =========================================================================
    // Approach 1: 4-Directional DFS — O(M * N) Time, O(M * N) Space
    // =========================================================================
    int[][] dirn = {{0, 1}, {1, 0}, {-1, 0}, {0, -1}};

    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        ArrayList<int[]> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int[] end = dfs(i, j, land, n, m);
                    list.add(new int[]{i, j, end[0], end[1]});
                }
            }
        }

        return list.toArray(new int[list.size()][]);
    }

    private int[] dfs(int i, int j, int[][] land, int n, int m) {
        land[i][j] = 0;
        int[] ans = new int[]{i, j};

        for (int[] dir : dirn) {
            int ni = i + dir[0];
            int nj = j + dir[1];
            if (ni >= 0 && nj >= 0 && ni < n && nj < m && land[ni][nj] == 1) {
                int[] sub = dfs(ni, nj, land, n, m);
                ans[0] = Math.max(ans[0], sub[0]);
                ans[1] = Math.max(ans[1], sub[1]);
            }
        }

        return ans;
    }

    // =========================================================================
    // Approach 2: Greedy Rectangular Expansion — Optimal O(M * N) Time, O(1) Space
    // =========================================================================
    /*
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int r = i;
                    int c = j;

                    // Expand downward to find bottom edge
                    while (r + 1 < m && land[r + 1][j] == 1) r++;

                    // Expand rightward to find right edge
                    while (c + 1 < n && land[i][c + 1] == 1) c++;

                    result.add(new int[]{i, j, r, c});

                    // Mark the entire rectangle as visited in-place
                    for (int x = i; x <= r; x++) {
                        for (int y = j; y <= c; y++) {
                            land[x][y] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
    */
}
