/**
 * Problem: Topological Sort
 * Platform: GeeksforGeeks
 * Difficulty: Medium
 * Problem Link: https://www.geeksforgeeks.org/problems/topological-sort/1
 *
 * Approach:
 * 1. DFS Post-Order Finish Time:
 *    - In a Directed Acyclic Graph (DAG), for every directed edge `u -> v`, vertex `u` must
 *      appear before `v` in the topological ordering.
 *    - When performing DFS, all reachable descendants `v` of `u` finish exploring and get
 *      pushed onto a `Stack` before `u` itself finishes.
 * 2. Multi-Component Traversal:
 *    - Iterate through all vertices `0` to `n - 1` to cover disconnected components. For every
 *      unvisited vertex `i`, run `dfs(adj, i, visited, stk)`.
 *    - Inside `dfs`, mark `visited[u] = true`, recursively visit all unvisited neighbors `v`,
 *      and push `u` onto `stk` upon exiting (post-order).
 * 3. Build Result:
 *    - Pop elements one by one from `stk` into `ans` to reverse the post-order finish sequence,
 *      yielding a valid topological ordering.
 *
 * Time Complexity: O(V + E) — every vertex and directed edge is visited once.
 * Space Complexity: O(V) — for the `visited` array, `Stack`, and DFS recursion stack.
 */

import java.util.*;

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
