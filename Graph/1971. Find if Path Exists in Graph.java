/**
 * LeetCode 1971. Find if Path Exists in Graph
 * Link: https://leetcode.com/problems/find-if-path-exists-in-graph/
 * 
 * Intuition:
 * - Represent the undirected graph using an adjacency list so we can quickly look up neighbors.
 * - Start a Depth-First Search (DFS) from the `source` vertex and explore all reachable nodes.
 * - Track visited vertices to prevent infinite loops in cyclic graphs and avoid redundant work.
 * - If `destination` is reached during traversal, return true; if the component is exhausted 
 *   without finding it, return false.
 * 
 * Complexity:
 * - Time Complexity: O(V + E), where V = n (vertices) and E = edges.length.
 *   Building the adjacency list takes O(V + E), and DFS visits each vertex and edge at most once.
 * - Space Complexity: O(V + E)
 *   - Adjacency list stores 2*E entries across V lists: O(V + E)
 *   - Visited array: O(V)
 *   - Recursion call stack in the worst case (a linear chain graph): O(V)
 */
class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // Initialize adjacency list for all n vertices
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Populate undirected edges
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        
        // Trigger DFS from source to check reachability of destination
        return dfs(adj, source, destination, visited);
    }

    private boolean dfs(ArrayList<ArrayList<Integer>> adj, int u, int d, boolean[] visited) {
        // Base case: target vertex reached
        if (u == d) return true;
        
        visited[u] = true;
        
        // Explore all unvisited neighbors
        for (int v : adj.get(u)) {
            if (!visited[v] && dfs(adj, v, d, visited)) {
                return true;
            }
        }
        
        return false;
    }
}
