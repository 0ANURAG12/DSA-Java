/**
 * Problem: Detect Cycle in an Undirected Graph
 * Platform: GeeksforGeeks
 * Difficulty: Medium
 * Problem Link: https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1
 *
 * Approach 1 (DFS with Parent Tracking):
 * 1. Build an undirected adjacency list (`HashMap<Integer, ArrayList<Integer>>`) from the `edges` array.
 * 2. Iterate through all vertices `0` to `V - 1` to handle disconnected components, starting a DFS
 *    from every unvisited vertex with `parent = -1`.
 * 3. Inside `dfs(map, u, visited, parent)`:
 *    - Mark `visited[u] = true`.
 *    - For each neighbor `v` of `u`:
 *      - If `!visited[v]`, recursively explore `dfs(map, v, visited, u)`.
 *      - Else if `v != parent`, we reached an already-visited ancestor/node via a different edge,
 *        confirming a cycle (`return true`).
 *
 * Approach 2 (BFS with Parent Tracking):
 * 1. For each unvisited vertex `i`, enqueue `{i, -1}` and mark `visited[i] = true`.
 * 2. Pop `{u, parent}` from the queue and inspect each neighbor `v`:
 *    - Skip if `v == parent`.
 *    - If `!visited[v]`, mark visited and enqueue `{v, u}`; otherwise a cycle is found (`return true`).
 *
 * Time Complexity: O(V + E) — every vertex and undirected edge is explored at most once.
 * Space Complexity: O(V + E) — for storing the adjacency list, `visited` array, and recursion stack / queue.
 */

import java.util.*;

// ============================================================================
// Approach 1: Depth-First Search (DFS)
// ============================================================================
class Solution {
    public boolean isCycle(int V, int[][] edges) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
        for (int[] arr : edges) {
            int u = arr[0];
            int v = arr[1];
            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfs(map, i, visited, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(Map<Integer, ArrayList<Integer>> map, int u, boolean[] visited, int parent) {
        visited[u] = true;
        for (int v : map.getOrDefault(u, new ArrayList<>())) {
            if (!visited[v]) {
                if (dfs(map, v, visited, u)) {
                    return true;
                }
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }
}

// ============================================================================
// Approach 2: Breadth-First Search (BFS)
// ============================================================================
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];

        Queue<int[]> queue = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                queue.offer(new int[]{i, -1});
                visited[i] = true;

                while (!queue.isEmpty()) {
                    int[] p = queue.poll();
                    int u = p[0];
                    int parent = p[1];

                    for (int v : adj.get(u)) {
                        if (v == parent) {
                            continue;
                        }

                        if (!visited[v]) {
                            visited[v] = true;
                            queue.offer(new int[]{v, u});
                        } else {
                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }
}
