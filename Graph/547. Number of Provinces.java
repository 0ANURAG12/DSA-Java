/**
 * Problem: 547. Number of Provinces
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/number-of-provinces/
 *
 * Approach:
 * 1. Convert Adjacency Matrix to Adjacency List:
 *    - Build an undirected graph `adj` of size `n` from the `isConnected` matrix by adding
 *      edges `(i, j)` and `(j, i)` whenever `i != j` and `isConnected[i][j] == 1`.
 * 2. Count Connected Components via DFS:
 *    - Maintain a `visited` boolean array of size `n` and a `count` variable initialized to `0`.
 *    - Iterate through all cities `0` to `n - 1`. Whenever an unvisited city `i` is encountered,
 *      launch `dfs(adj, i, visited)` to mark every city in that connected component as visited,
 *      and increment `count` by 1.
 * 3. Return `count` as the total number of provinces.
 *
 * Time Complexity: O(N^2) — scanning the `N x N` `isConnected` matrix dominates, while DFS visits
 *                  each vertex and edge in O(N + E) where E <= N^2.
 * Space Complexity: O(N^2) — for the adjacency list in the worst case (a complete graph), plus
 *                   O(N) for `visited` and the recursion stack. (Note: traversing `isConnected`
 *                   directly inside DFS reduces auxiliary space to O(N).)
 */

import java.util.*;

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
