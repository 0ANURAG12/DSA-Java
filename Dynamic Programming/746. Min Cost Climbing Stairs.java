/**
- Problem: 746. Min Cost Climbing Stairs
- Difficulty: Easy
- LeetCode Link: https://leetcode.com/problems/min-cost-climbing-stairs/
 *
- Approach 1: Top-Down Dynamic Programming (Recursion + Memoization)
- 1. State Definition:
-    - Let `solve(i, n, cost, t)` represent the minimum cost to reach the top of the floor
-      (index `n`) starting from step `i`.
-    - Since we can start at either index `0` or index `1`, the final answer is
-      `Math.min(solve(0, ...), solve(1, ...))`.
- 2. Base Case & Memoization Check:
-    - If `i >= n`, we have reached or passed the top—return `0` additional cost.
-    - If `t[i] != -1`, return the cached minimum cost from step `i` in O(1) time.
- 3. Recurrence Relation:
-    - Paying `cost[i]` lets us jump either 1 step (`i + 1`) or 2 steps (`i + 2`):
-      `t[i] = cost[i] + Math.min(solve(i + 1), solve(i + 2))`.
 *
- Time Complexity: O(N) — each step `i` from `0` to `n - 1` is computed once and cached in `t`.
- Space Complexity: O(N) — memoization array `t` of size `n` plus O(N) recursion call stack depth.
 *
- Approach 2: Bottom-Up Dynamic Programming (Tabulation)
- 1. Table Setup:
-    - Allocate `t` of size `n + 1` where `t[i]` stores the minimum cost to reach the top from step `i`.
-    - Base case: `t[n] = 0` (already at the top).
- 2. Reverse Iteration (`i = n - 1` down to `0`):
-    - Compute `t[i]` using already-solved future states `t[i + 1]` and `t[i + 2]`.
-    - Return `Math.min(t[0], t[1])`.
 *
- Time Complexity: O(N) — single backward loop of `N` iterations.
- Space Complexity: O(N) — `t` array of size `n + 1` (eliminates recursion stack overhead).
 *
- Alternative Approach: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
- - Since `t[i]` only depends on the next two states (`t[i + 1]` and `t[i + 2]`), maintain just
-   two rolling variables (`next1` and `next2`) during the backward scan instead of an array.
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Top-Down DP (Recursion + Memoization) — O(N) Time, O(N) Space
    // =========================================================================
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] t = new int[n];
        Arrays.fill(t, -1);
        return Math.min(solve(0, n, cost, t), solve(1, n, cost, t));
    }

    private int solve(int i, int n, int[] cost, int[] t) {
        if (i >= n) return 0;
        if (t[i] != -1) return t[i];

        int ans = Integer.MAX_VALUE;
        if (i + 1 <= n) ans = Math.min(ans, cost[i] + solve(i + 1, n, cost, t));
        if (i + 2 <= n) ans = Math.min(ans, cost[i] + solve(i + 2, n, cost, t));

        return t[i] = ans;
    }

    // =========================================================================
    // Approach 2: Bottom-Up DP (Tabulation) — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] t = new int[n + 1];
        t[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            int ans = Integer.MAX_VALUE;
            if (i + 1 <= n) ans = Math.min(ans, cost[i] + t[i + 1]);
            if (i + 2 <= n) ans = Math.min(ans, cost[i] + t[i + 2]);
            t[i] = ans;
        }

        return Math.min(t[0], t[1]);
    }
    */

    // =========================================================================
    // Approach 3: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
    // =========================================================================
    /*
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int next1 = 0; // Represents t[i + 1]
        int next2 = 0; // Represents t[i + 2]

        for (int i = n - 1; i >= 0; i--) {
            int curr = cost[i] + Math.min(next1, next2);
            next2 = next1;
            next1 = curr;
        }

        return Math.min(next1, next2);
    }
    */
}
