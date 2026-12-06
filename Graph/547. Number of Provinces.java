/**
 * Problem: 547. Number of Provinces
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/number-of-provinces/
 *
 * Approach 1 (Direct DFS on Adjacency Matrix — Space Optimized):
 * 1. Maintain a `visited` boolean array of size `n` and a `count` variable initialized to `0`.
 * 2. Iterate through all cities `0` to `n - 1`. Whenever an unvisited city `i` is encountered,
 *    launch `dfs(adj, i, visited)` and increment `count` by 1.
 * 3. Inside `dfs`, mark `visited[u] = true` and scan row `u` of `adj` (`v = 0` to `n - 1`):
 *    - If `!visited[v]` and `adj[u][v] == 1`, recursively visit city `v`.
 * 4. Return `count` as the total number of connected components (provinces).
 *
 * Approach 2 (Adjacency List Conversion + DFS):
 * 1. Convert the `n x n` `isConnected` matrix into an undirected adjacency list `adj`.
 * 2. Run DFS from every unvisited city `i` and increment `count` per connected component.
 *
 * Time Complexity: O(N^2) — every cell of the `N x N` matrix is checked once across all DFS calls.
 * Space Complexity:
 * - Approach 1: O(N) — only the `visited` array and recursion stack are needed.
 * - Approach 2: O(N^2) — for storing the adjacency list in a dense graph.
 */

import java.util.*;

// ============================================================================
// Approach 1: Direct DFS on Adjacency Matrix (O(N) Space)
// ============================================================================
class Solution {
    public int findCircleNum(int[][] adj) {
        int n = adj.length;

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, i, visited);
                count++;
            }
        }

        return count;
    }

    private void dfs(int[][] adj, int u, boolean[] visited) {
        visited[u] = true;
        for (int v = 0; v < adj.length; v++) {
            if (!visited[v] && adj[u][v] == 1) {
                dfs(adj, v, visited);
            }
        }
    }
}

// ============================================================================
// Approach 2: Adjacency List Conversion + DFS (O(N^2) Space)
// ============================================================================
class Solution {
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int n = isConnected.length;
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    continue;
                }
                if (isConnected[i][j] == 1) {
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, i, visited);
                count++;
            }
        }

        return count;
    }

    private void dfs(ArrayList<ArrayList<Integer>> adj, int u, boolean[] visited) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(adj, v, visited);
            }
        }
    }
}
