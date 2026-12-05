/**
 * Problem: Topological Sort
 * Platform: GeeksforGeeks
 * Difficulty: Medium
 * Problem Link: https://www.geeksforgeeks.org/problems/topological-sort/1
 *
 * Approach 1 (DFS with Post-Order Stack):
 * 1. In a Directed Acyclic Graph (DAG), for every directed edge `u -> v`, vertex `u` must appear
 *    before `v` in the topological ordering.
 * 2. Run DFS across all unvisited vertices `0` to `n - 1`. Push each vertex `u` onto a `Stack`
 *    only after all of its reachable descendants `v` have been visited (post-order).
 * 3. Pop elements from the stack into `ans` to reverse the finish order and get a valid
 *    topological sort.
 *
 * Approach 2 (BFS — Kahn's Algorithm):
 * 1. Compute `inDegree[v]` (number of incoming edges) for every vertex `0` to `n - 1`.
 * 2. Enqueue all vertices with `inDegree[i] == 0` (nodes with no prerequisites).
 * 3. Repeatedly poll vertex `u` from the queue, append it to `ans`, and decrement `inDegree[v]`
 *    for each outgoing neighbor `v`. Whenever `inDegree[v]` drops to `0`, enqueue `v`.
 *
 * Time Complexity: O(V + E) — every vertex and directed edge is processed once in both approaches.
 * Space Complexity: O(V) — for `visited` + `Stack` + recursion stack (DFS) or `inDegree` + `Queue` (BFS).
 */

import java.util.*;

// ============================================================================
// Approach 1: Depth-First Search (DFS + Post-Order Stack)
// ============================================================================
class Solution {
    public ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        Stack<Integer> stk = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(adj, i, visited, stk);
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        while (!stk.isEmpty()) {
            ans.add(stk.pop());
        }

        return ans;
    }

    private void dfs(ArrayList<ArrayList<Integer>> adj, int u, boolean[] visited, Stack<Integer> stk) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs(adj, v, visited, stk);
            }
        }
        stk.push(u);
    }
}

// ============================================================================
// Approach 2: Breadth-First Search (Kahn's Algorithm / In-Degree)
// ============================================================================
class Solution {
    public ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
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

        ArrayList<Integer> ans = new ArrayList<>();
        while (!queue.isEmpty()) {
            int u = queue.poll();

            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    queue.offer(v);
                }
            }
            ans.add(u);
        }

        return ans;
    }
}
