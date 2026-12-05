/**
 * Problem: Detect Cycle in a Directed Graph
 * Platform: GeeksforGeeks
 * Difficulty: Medium
 * Problem Link: https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
 *
 * Approach:
 * 1. Track Two States per Vertex (`visited` & `inRecursion`):
 *    - `visited[u]`: marks whether node `u` has ever been explored so we don't repeat work.
 *    - `inRecursion[u]`: marks whether node `u` is currently on the active DFS call stack
 *      (current recursion path).
 * 2. Multi-Component DFS Traversal:
 *    - Loop over all vertices `0` to `n - 1` to cover disconnected components. For each unvisited
 *      node `i`, run `dfs(adj, i, visited, inRecursion)`.
 * 3. Back-Edge Detection inside `dfs`:
 *    - Set `visited[u] = true` and `inRecursion[u] = true` upon entering node `u`.
 *    - For each directed neighbor `v` in `adj.get(u)`:
 *      - If `!visited[v]`, recursively explore `v`; if it finds a cycle, propagate `true`.
 *      - Else if `inRecursion[v]` is `true`, we have encountered an ancestor on the current
 *        recursion path (a back-edge), confirming a directed cycle (`return true`).
 *    - Upon finishing all neighbors of `u` (backtracking), reset `inRecursion[u] = false` so
 *      cross/forward edges from other paths do not cause false positives.
 *
 * Time Complexity: O(V + E) — every vertex and directed edge is visited at most once.
 * Space Complexity: O(V) — for the `visited` array, `inRecursion` array, and recursion call stack.
 */

import java.util.*;

class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        boolean[] inRecursion = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i] && !inRecursion[i] && dfs(adj, i, visited, inRecursion)) {
                return true;
            }
        }

        return false;
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, boolean[] visited, boolean[] inRecursion) {
        visited[u] = true;
        inRecursion[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v] && !inRecursion[v]) {
                if (dfs(adj, v, visited, inRecursion)) {
                    return true;
                }
            } else if (inRecursion[v]) {
                return true;
            }
        }

        // Backtrack: remove current node from the active recursion path
        inRecursion[u] = false;
        return false;
    }
}
