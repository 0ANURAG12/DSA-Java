/**
- Problem: 261. Graph Valid Tree
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/graph-valid-tree/
- NeetCode Link: https://neetcode.io/problems/valid-tree
 *
- Approach 1: Incremental Cycle Check + Connectivity DFS
- 1. Definition of a Valid Tree: An undirected graph with `n` nodes is a valid tree if and
-    only if it is:
-    a) Acyclic (no cycles exist).
-    b) Fully connected (all `n` nodes belong to a single connected component).
- 2. Incremental Cycle Detection:
-    - Build the adjacency list edge by edge. Before adding `[u, v]`, run a DFS (`pathValid`)
-      to verify whether `v` is already reachable from `u`.
-    - If a path already exists (`dfs` returns `true`), adding `[u, v]` forms a cycle—return `false`.
- 3. Verify Full Connectivity:
-    - Run one final DFS starting from node `0` (passing `d = -1` so traversal visits the entire
-      reachable component without stopping early).
-    - Check the `visited` array; if any node `0..n-1` remains unvisited, the graph is
-      disconnected—return `false`. Otherwise, return `true`.
 *
- Time Complexity: O(N^2) — in the worst case (a tree with `N - 1` edges), we run a DFS over up to `N` nodes for each edge.
- Space Complexity: O(N) — O(N) for the adjacency list (at most `N - 1` edges), O(N) for `visited`, and O(N) recursion stack.
 *
- Alternative Approach: Single-Pass DFS with Parent Tracking (Optimal O(N))
- - Quick Early Exit: A valid tree with `n` vertices MUST have exactly `n - 1` edges. If
-   `edges.length != n - 1`, return `false` immediately.
- - Once `edges.length == n - 1` is guaranteed, the graph is a valid tree if and only if it is
-   fully connected (or acyclic):
-   - Build the complete adjacency list in O(N), run a single DFS from node `0` tracking `parent`
-     to avoid false cycle detection on the undirected back-edge, and confirm all `n` nodes are visited.
- - Time Complexity: O(N) — `V = N` and `E = N - 1`, so adjacency list construction and DFS take O(V + E) = O(N).
- - Space Complexity: O(N) — adjacency list, `visited` array, and recursion stack each take O(N).
 */

class Solution {
    // =========================================================================
    // Approach 1: Incremental Cycle Check + Connectivity DFS — O(N^2) Time
    // =========================================================================
    public boolean validTree(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 1: Ensure adding each edge does not create a cycle
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            if (!pathValid(n, adj, u, v)) {
                return false;
            }
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // Step 2: Ensure all nodes are connected in a single component
        boolean[] visited = new boolean[n];
        dfs(adj, 0, -1, visited);
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                return false;
            }
        }

        return true;
    }

    private boolean pathValid(int n, ArrayList<ArrayList<Integer>> adj, int s, int d) {
        boolean[] visited = new boolean[n];
        // If a path already exists between s and d, adding edge (s, d) forms a cycle
        return !dfs(adj, s, d, visited);
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, int d, boolean[] visited) {
        visited[u] = true;

        if (u == d) return true;

        for (int v : adj.get(u)) {
            if (!visited[v] && dfs(adj, v, d, visited)) {
                return true;
            }
        }

        return false;
    }

    // =========================================================================
    // Approach 2: Single-Pass DFS with Edge Count Check — Optimal O(N) Time
    // =========================================================================
    /*
    public boolean validTree(int n, int[][] edges) {
        // A tree with n nodes must have exactly n - 1 edges
        if (edges.length != n - 1) return false;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[n];
        if (hasCycle(adj, 0, -1, visited)) return false;

        // Verify all nodes were reached (graph is fully connected)
        for (boolean v : visited) {
            if (!v) return false;
        }

        return true;
    }

    private boolean hasCycle(ArrayList<ArrayList<Integer>> adj, int u, int parent, boolean[] visited) {
        visited[u] = true;

        for (int v : adj.get(u)) {
            if (v == parent) continue; // Ignore the edge we just came from
            if (visited[v] || hasCycle(adj, v, u, visited)) {
                return true;
            }
        }

        return false;
    }
    */
}
