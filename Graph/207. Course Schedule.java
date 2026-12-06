/**
 * Problem: 207. Course Schedule
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/course-schedule/
 *
 * Approach 1 (DFS Cycle Detection with Recursion Stack):
 * 1. Build a directed graph `adj` of `n` courses where each prerequisite pair `[v, u]` adds a
 *    directed edge `u -> v` (course `u` must be taken before course `v`).
 * 2. Track two boolean states per course: `visited` (ever explored) and `inRecursion`
 *    (currently on the active DFS recursion path).
 * 3. Iterate through all courses `0` to `n - 1` to cover disconnected components. For each
 *    unvisited course `i`, run `dfs`:
 *    - Mark `visited[u] = true` and `inRecursion[u] = true`.
 *    - For each dependent course `v` in `adj.get(u)`:
 *      - If `!visited[v]` and `dfs(adj, v, visited, inRecursion)` returns `true`, a cycle exists.
 *      - Else if `inRecursion[v]` is `true`, we hit a back-edge on the current path (cycle detected).
 *    - Reset `inRecursion[u] = false` when backtracking.
 * 4. If any cycle is found, return `false`; otherwise return `true`.
 *
 * Approach 2 (BFS — Kahn's Algorithm / Topological Sort):
 * 1. Build the directed adjacency list `adj` (`u -> v`) and compute `inDegree[v]` (number of
 *    prerequisites for each course `v`).
 * 2. Enqueue all courses with `inDegree[i] == 0` (courses with no prerequisites).
 * 3. Repeatedly poll course `u` from the queue, increment `count`, and decrement `inDegree[v]`
 *    for each dependent course `v`. Whenever `inDegree[v]` reaches `0`, enqueue `v`.
 * 4. All `n` courses can be finished if and only if `count == n` (no cycle blocks remaining nodes).
 *
 * Time Complexity: O(V + E) — where `V = n` (courses) and `E = prerequisites.length`.
 * Space Complexity: O(V + E) — for storing the adjacency list, state/in-degree arrays, and
 *                   recursion stack / queue.
 */

import java.util.*;

// ============================================================================
// Approach 1: Depth-First Search (DFS + inRecursion)
// ============================================================================
class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            int v = p[0];
            int u = p[1];
            adj.get(u).add(v);
        }

        boolean[] visited = new boolean[n];
        boolean[] inRecursion = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i] && dfs(adj, i, visited, inRecursion)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, boolean[] visited, boolean[] inRecursion) {
        visited[u] = true;
        inRecursion[u] = true;

        for (int v : adj.get(u)) {
            if (!visited[v]) {
                if (dfs(adj, v, visited, inRecursion)) {
                    return true;
                }
            } else if (inRecursion[v]) {
                return true;
            }
        }

        // Backtrack: remove current course from the active recursion path
        inRecursion[u] = false;
        return false;
    }
}

// ============================================================================
// Approach 2: Breadth-First Search (Kahn's Algorithm / Topological Sort)
// ============================================================================
class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[n];

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] p : prerequisites) {
            int v = p[0];
            int u = p[1];
            adj.get(u).add(v);
            inDegree[v]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                q.offer(i);
            }
        }

        int count = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            count++;
            for (int v : adj.get(u)) {
                inDegree[v]--;
                if (inDegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return count == n;
    }
}
