/**
- Problem: 323. Number of Connected Components in an Undirected Graph
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/number-of-connected-components-in-an-undirected-graph/
- NeetCode Link: https://neetcode.io/problems/count-connected-components
 *
- Approach 1: Depth-First Search (DFS) Connected Components Traversal
- 1. Build Undirected Adjacency List:
-    - Initialize an adjacency list `adj` of size `n` and add bidirectional edges `(u, v)`
-      and `(v, u)` for every edge in `edges`.
- 2. Iterate Over All Vertices:
-    - Maintain a `visited` boolean array of size `n` and a component counter `count = 0`.
-    - Loop through every node `i` from `0` to `n - 1`. Whenever an unvisited node is found,
-      it marks the discovery of a new connected component: launch `dfs` to mark all reachable
-      nodes in that component as visited and increment `count++`.
- 3. Return Total Components: After scanning all `n` nodes, return `count`.
 *
- Time Complexity: O(V + E) — building the adjacency list takes O(V + E), and each vertex and edge is visited at most once during DFS.
- Space Complexity: O(V + E) — O(V + E) for the adjacency list, O(V) for the `visited` array, and O(V) worst-case recursion call stack.
 *
- Alternative Approach: Breadth-First Search (BFS) — Iterative Component Exploration
- - Build the same undirected adjacency list and iterate `i` from `0` to `n - 1`.
- - For each unvisited node `i`, increment `count++`, mark `visited[i] = true`, and push `i`
-   into a `Queue<Integer>` to iteratively visit and mark all nodes in its component level by level.
- - Time Complexity: O(V + E)
- - Space Complexity: O(V + E) — uses a queue of up to O(V) nodes instead of recursion stack frames.
 */

class Solution {
    // =========================================================================
    // Approach 1: Depth-First Search (DFS)
    // =========================================================================
    public int countComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, i, visited, -1);
                count++;
            }
        }

        return count;
    }

    private void dfs(ArrayList<ArrayList<Integer>> adj, int u, boolean[] visited, int parent) {
        visited[u] = true;

        for (int v : adj.get(u)) {
            if (v == parent) continue;
            if (!visited[v]) {
                dfs(adj, v, visited, u);
            }
        }
    }

    // =========================================================================
    // Approach 2: Breadth-First Search (BFS)
    // =========================================================================
    /*
    public int countComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        boolean[] visited = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                count++;
                Queue<Integer> queue = new LinkedList<>();
                queue.offer(i);
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    for (int neighbor : adj.get(curr)) {
                        if (!visited[neighbor]) {
                            visited[neighbor] = true;
                            queue.offer(neighbor);
                        }
                    }
                }
            }
        }

        return count;
    }
    */
}
