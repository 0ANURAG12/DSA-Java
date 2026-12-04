/**
 * Problem: 417. Pacific Atlantic Water Flow
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/pacific-atlantic-water-flow/
 *
 * Approach:
 * 1. Reverse Flow Thinking: Instead of simulating water flowing downhill from every cell to
 *    the oceans, start from the ocean borders and traverse uphill (`heights[ni][nj] >= parent`).
 * 2. Track Reachability with `state` & `visited`:
 *    - Pass 1 (Pacific Ocean): Run DFS from all top-row (`i == 0`) and left-column (`j == 0`)
 *      cells using a fresh `visited` matrix, incrementing `state[i][j]` by 1 for every reachable cell.
 *    - Pass 2 (Atlantic Ocean): Reset `visited` and run DFS from all bottom-row (`i == n - 1`)
 *      and right-column (`j == m - 1`) cells, incrementing `state[i][j]` by 1 again.
 * 3. Collect Intersection: Any cell with `state[i][j] == 2` was reached from both oceans; add
 *    `List.of(i, j)` to the final result list.
 *
 * Time Complexity: O(N * M) — each cell is visited at most once per ocean DFS pass.
 * Space Complexity: O(N * M) — for the `state` matrix, `visited` matrix, and DFS recursion stack.
 */

import java.util.*;

class Solution {
    int[][] dir = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};
    int n, m;
    int[][] state, heights;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.n = heights.length;
        this.m = heights[0].length;
        this.state = new int[n][m];
        this.heights = heights;
        boolean[][] visited = new boolean[n][m];

        for (int[] s : state) {
            Arrays.fill(s, 0);
        }

        // Pass 1: Traverse uphill from Pacific border (top row & left column)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 || j == 0) {
                    dfs(i, j, heights[i][j], visited);
                }
            }
        }

        // Pass 2: Traverse uphill from Atlantic border (bottom row & right column)
        visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == n - 1 || j == m - 1) {
                    dfs(i, j, heights[i][j], visited);
                }
            }
        }

        // Collect all cells reachable from both oceans
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (state[i][j] == 2) {
                    ans.add(List.of(i, j));
                }
            }
        }

        return ans;
    }

    private void dfs(int i, int j, int parent, boolean[][] visited) {
        if (visited[i][j]) {
            return;
        }
        visited[i][j] = true;
        state[i][j] += 1;

        for (int[] d : dir) {
            int ni = i + d[0];
            int nj = j + d[1];
            if (ni >= 0 && nj >= 0 && ni < n && nj < m && !visited[ni][nj] && heights[ni][nj] >= parent) {
                dfs(ni, nj, heights[ni][nj], visited);
            }
        }
    }
}
