/**
- Problem: 70. Climbing Stairs
- Difficulty: Easy
- LeetCode Link: https://leetcode.com/problems/climbing-stairs/
 *
- Approach 1: Top-Down Dynamic Programming (Recursion + Memoization)
- 1. State Definition:
-    - Let `solve(i, n)` represent the total number of distinct ways to reach step `n` starting
-      from the current step `i`.
- 2. Base Case & Memoization Check:
-    - If `i == n`, we have reached the top of the staircase—return `1` valid way.
-    - If `dp[i] != -1`, return the already computed subproblem result in O(1) time.
- 3. Recurrence Relation:
-    - From step `i`, we can take either 1 step (`i + 1`) or 2 steps (`i + 2`), provided we do
-      not overshoot `n`:
-      `dp[i] = solve(i + 1, n) + solve(i + 2, n)`.
 *
- Time Complexity: O(N) — each state `i` from `0` to `n` is computed once and cached in `dp`.
- Space Complexity: O(N) — `dp` array of size `n + 1` plus O(N) maximum recursion call stack depth.
 *
- Alternative Approach: Bottom-Up Space-Optimized DP (Fibonacci Pattern) — O(N) Time, O(1) Space
- - Notice that the number of ways to reach step `i` depends only on the previous two steps
-   (`ways[i] = ways[i - 1] + ways[i - 2]`).
- - Maintain just two variables (`prev1` and `prev2`) and iterate from `3` to `n`, updating them
-   in-place without allocating a `dp` array or using recursion stack space.
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Top-Down DP (Memoization) — O(N) Time, O(N) Space
    // =========================================================================
    int[] dp;

    public int climbStairs(int n) {
        dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return solve(0, n);
    }

    private int solve(int i, int n) {
        if (i == n) return dp[i] = 1;
        if (dp[i] != -1) return dp[i];

        dp[i] = 0;
        if (i + 1 <= n) dp[i] += solve(i + 1, n);
        if (i + 2 <= n) dp[i] += solve(i + 2, n);

        return dp[i];
    }

    // =========================================================================
    // Approach 2: Bottom-Up Space-Optimized DP — O(N) Time, O(1) Space
    // =========================================================================
    /*
    public int climbStairs(int n) {
        if (n <= 2) return n;

        int prev2 = 1; // Ways to reach step 1
        int prev1 = 2; // Ways to reach step 2

        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
    */
}
