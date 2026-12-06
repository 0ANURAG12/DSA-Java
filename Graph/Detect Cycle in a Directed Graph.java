/**
 * Problem: Detect Cycle in a Directed Graph
 * Platform: GeeksforGeeks
 * Difficulty: Medium
 * Problem Link: https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1
 *
 * Approach 1 (DFS with Recursion Stack Tracking):
 * 1. Maintain two boolean arrays per vertex: `visited` (ever explored) and `inRecursion`
 *    (currently on the active DFS call stack).
 * 2. Run DFS across all unvisited vertices `0` to `n - 1` to cover disconnected components.
 * 3. If a neighbor `v` has `inRecursion[v] == true`, a back-edge to an active ancestor exists,
 *    confirming a directed cycle (`return true`). Reset `inRecursion[u] = false` on backtrack.
 *
 * Approach 2 (BFS — Kahn's Algorithm / Topological Sort):
 * 1. Compute `inDegree[v]` (number of incoming edges) for every vertex `0` to `n - 1`.
 * 2. Enqueue all vertices with `inDegree[i] == 0`.
 * 3. Repeatedly poll vertex `u` from the queue, increment `count` (number of processed nodes),
 *    and decrement `inDegree[v]` for each outgoing neighbor `v`. Whenever `inDegree[v]` reaches
 *    `0`, enqueue `v`.
 * 4. A valid topological ordering exists for all `n` vertices if and only if the graph is a DAG.
 *    If `count != n`, at least one cycle prevented remaining vertices from reaching `inDegree == 0`
 *    (`return !(count == n)`).
 *
 * Time Complexity: O(V + E) — every vertex and directed edge is processed at most once in both approaches.
 * Space Complexity: O(V) — for `visited` + `inRecursion` + recursion stack (DFS) or `inDegree` + `Queue` (BFS).
 */

import java.util.*;

// ============================================================================
// Approach 1: Depth-First Search (DFS + inRecursion)
// ============================================================================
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

// ============================================================================
// Approach 2: Breadth-First Search (Kahn's Algorithm / In-Degree)
// ============================================================================
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        int[] inDegree = new int[n];

        for (int u = 0; u < n; u++) {
            for (int v : adj.get(u)) {
                inDegree[v]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        int count = 0;
        while (!queue.isEmpty()) {
            count++;
            int u = queue.poll();
            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return !(count == n);
    }
}
