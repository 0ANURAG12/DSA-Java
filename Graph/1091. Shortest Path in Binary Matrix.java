/**
- Problem: 1091. Shortest Path in Binary Matrix
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
- Approach 1: 8-Directional Breadth-First Search (BFS) with Visited Matrix
- 1. Edge Case Guard:
-    - A clear path must start at `(0, 0)` and end at `(n - 1, n - 1)`. If either cell is blocked
-      (`grid[0][0] == 1` or `grid[n - 1][n - 1] == 1`), return `-1` immediately.
- 2. BFS State & Initialization:
-    - Because every step has an equal weight of `1`, standard BFS guarantees that the first time
-      we reach `(n - 1, n - 1)`, we have found the shortest path.
-    - Enqueue `{0, 0, 1}` (row, col, path length starting at 1) into a `Queue<int[]>` and mark
-      `visited[0][0] = true`.
- 3. 8-Directional Expansion:
-    - Pop `(i, j, steps)` from the queue. If `i == n - 1 && j == n - 1`, return `steps`.
-    - Explore all 8 adjacent directions (`dir`). For every valid in-bounds, unvisited, clear
-      cell (`grid[ni][nj] == 0`), mark `visited[ni][nj] = true` upon enqueuing (preventing
-      duplicate entries in the queue) and push `{ni, nj, steps + 1}`.
- 4. Unreachable Target: If the queue empties without reaching the bottom-right cell, return `-1`.
 *
- Time Complexity: O(N^2) — each cell in the `N x N` grid is enqueued and processed at most once, checking 8 neighbors per cell.
- Space Complexity: O(N^2) — `visited` boolean matrix takes O(N^2) and the BFS queue holds at most O(N^2) cells.
 *
- Alternative Approach: Level-by-Level BFS with In-Place Grid Marking — O(N^2) Time, O(N^2) Worst-Case Queue Space
- - Instead of allocating a separate `boolean[][] visited` matrix and storing `steps` inside
-   every queue tuple, mutate `grid[ni][nj] = 1` directly when visiting a cell and track path
-   length using outer level-size loops (`int size = que.size()`).
- - Time Complexity: O(N^2)
- - Space Complexity: O(N^2) — eliminates the auxiliary `visited` array and 3rd tuple element.
 */

class Solution {
    // =========================================================================
    // Approach 1: 8-Directional BFS with Visited Matrix
    // =========================================================================
    int[][] dir = new int[][]{
        {0, 1}, {0, -1}, {1, 0}, {-1, 0},
        {-1, -1}, {1, 1}, {-1, 1}, {1, -1}
    };

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;
        return bfs(grid, 0, 0);
    }

    private int bfs(int[][] grid, int si, int sj) {
        int n = grid.length;

        boolean[][] visited = new boolean[n][n];
        Queue<int[]> que = new LinkedList<>();

        que.offer(new int[]{si, sj, 1});
        visited[si][sj] = true;

        while (!que.isEmpty()) {
            int[] q = que.poll();
            int i = q[0];
            int j = q[1];
            int steps = q[2];

            if (i == n - 1 && j == n - 1) return steps;

            for (int[] d : dir) {
                int ni = i + d[0];
                int nj = j + d[1];
                if (ni >= 0 && nj >= 0 && ni < n && nj < n && !visited[ni][nj] && grid[ni][nj] == 0) {
                    que.offer(new int[]{ni, nj, steps + 1});
                    visited[ni][nj] = true;
                }
            }
        }

        return -1;
    }

    // =========================================================================
    // Approach 2: Level-by-Level BFS with In-Place Grid Marking
    // =========================================================================
    /*
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;

        int[][] directions = {
            {0, 1}, {0, -1}, {1, 0}, {-1, 0},
            {-1, -1}, {1, 1}, {-1, 1}, {1, -1}
        };

        Queue<int[]> que = new LinkedList<>();
        que.offer(new int[]{0, 0});
        grid[0][0] = 1; // Mark start as visited in-place
        int steps = 1;

        while (!que.isEmpty()) {
            int size = que.size();
            for (int k = 0; k < size; k++) {
                int[] curr = que.poll();
                int r = curr[0], c = curr[1];

                if (r == n - 1 && c == n - 1) return steps;

                for (int[] d : directions) {
                    int nr = r + d[0];
                    int nc = c + d[1];
                    if (nr >= 0 && nc >= 0 && nr < n && nc < n && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1;
                        que.offer(new int[]{nr, nc});
                    }
                }
            }
            steps++;
        }

        return -1;
    }
    */
}
