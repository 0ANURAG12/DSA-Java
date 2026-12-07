/**
- Problem: 684. Redundant Connection
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/redundant-connection/
 *
- Approach 1: Incremental Graph Construction + DFS Cycle Detection
- 1. Understand Tree Property: A tree with `N` nodes has `N - 1` edges and no cycles. Adding
-    one extra edge creates exactly one cycle; removing any edge in that cycle restores the tree.
- 2. Check Reachability Before Adding Edge:
-    - Maintain an adjacency list `adj` for nodes `1` to `N`.
-    - Iterate through `edges` in order. Before adding edge `[u, v]` to `adj`, run a DFS
-      (`validPath`) to check if `v` is already reachable from `u`.
- 3. Identify the Redundant Edge:
-    - If a path already exists between `u` and `v`, adding `[u, v]` closes a cycle, and since
-      we process edges sequentially, this edge is guaranteed to be the last edge in the input
-      that forms the cycle—return `[u, v]` immediately.
-    - Otherwise, add the undirected edge `(u, v)` to `adj` and continue.
 *
- Time Complexity: O(N^2) — for each of the `N` edges, we perform a DFS over up to `N` vertices/edges in the worst case.
- Space Complexity: O(N) — O(N) for the adjacency list (at most `N` edges), O(N) for `visited`, and O(N) recursion stack.
 *
- Alternative Approach: Breadth-First Search (BFS) Reachability Check / Kahn's Algorithm (Degree Pruning)
- - Same incremental edge check, replacing `dfs` with an iterative BFS `Queue` to verify whether `v` is already reachable from `u` before inserting `[u, v]`.
- - Alternatively, build the full graph and iteratively peel off leaf nodes (`degree == 1`) using a queue (topological peeling); the remaining nodes with `degree >= 2` form the cycle, so return the last edge in `edges` whose endpoints are both in the cycle (O(N) time).
- - Time Complexity: O(N^2) for incremental BFS; O(N) for leaf-pruning BFS.
- - Space Complexity: O(N)
 */

class Solution {
    // =========================================================================
    // Approach 1: Incremental DFS Cycle Detection
    // =========================================================================
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;

        // Nodes are 1-indexed from 1 to n
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            // If u and v are already connected, adding [u, v] creates a cycle
            if (validPath(n, adj, u, v)) {
                return new int[]{u, v};
            }

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        return new int[]{-1, -1};
    }

    public boolean validPath(int n, ArrayList<ArrayList<Integer>> adj, int source, int destination) {
        if (adj.size() < 1) return true;
        boolean[] visited = new boolean[n + 1];
        return dfs(adj, source, destination, visited);
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, int d, boolean[] visited) {
        if (u == d) return true;
        visited[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v] && dfs(adj, v, d, visited)) {
                return true;
            }
        }

        return false;
    }

    // =========================================================================
    // Approach 2: Leaf-Pruning BFS (Topological Peeling) — O(N) Time
    // =========================================================================
    /*
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] degree = new int[n + 1];

        for (int i = 0; i <= n; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
            degree[e[0]]++;
            degree[e[1]]++;
        }

        // Peel off all leaf nodes (degree == 1)
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 1; i <= n; i++) {
            if (degree[i] == 1) queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            degree[curr]--;
            for (int neighbor : adj.get(curr)) {
                if (degree[neighbor] > 1) {
                    degree[neighbor]--;
                    if (degree[neighbor] == 1) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Remaining nodes with degree >= 2 form the cycle; pick the last edge in input
        for (int i = n - 1; i >= 0; i--) {
            int u = edges[i][0], v = edges[i][1];
            if (degree[u] >= 2 && degree[v] >= 2) {
                return edges[i];
            }
        }

        return new int[]{-1, -1};
    }
    */
}
