/**
- Problem: 198. House Robber
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/house-robber/
 *
- Approach 1: Top-Down Dynamic Programming (Recursion + Memoization)
- 1. State Definition:
-    - Let `solve(i, n, nums, t)` represent the maximum money that can be robbed starting from
-      house index `i` up to `n - 1`.
- 2. Base Case & Memoization Check:
-    - If `i >= n`, no houses remain—return `0`.
-    - If `t[i] != -1`, return the cached optimal result for index `i` in O(1) time.
- 3. Choice / Recurrence Relation (Pick vs. Skip):
-    - Pick house `i`: gain `nums[i]` and skip adjacent house `i + 1` -> `nums[i] + solve(i + 2)`.
-    - Skip house `i`: move to house `i + 1` -> `solve(i + 1)`.
-    - Store and return `t[i] = Math.max(nums[i] + solve(i + 2), solve(i + 1))`.
 *
- Time Complexity: O(N) — each house index `i` from `0` to `n - 1` is evaluated once.
- Space Complexity: O(N) — memoization array `t` of size `n` plus O(N) recursion call stack depth.
 *
- Approach 2: Bottom-Up Dynamic Programming (Tabulation)
- 1. Table Setup:
-    - Allocate `t` of size `n + 1` where `t[i]` stores the max loot from houses `i..n-1`.
-    - Base cases: `t[n] = 0` (past the last house) and `t[n - 1] = nums[n - 1]` (only one house left).
- 2. Reverse Iteration (`i = n - 2` down to `0`):
-    - Compute `t[i] = Math.max(nums[i] + t[i + 2], t[i + 1])`.
-    - Return `t[0]`.
 *
- Time Complexity: O(N) — single backward loop of `N` iterations.
- Space Complexity: O(N) — `t` array of size `n + 1` (eliminates recursion stack overhead).
 *
- Alternative Approach: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
- - Since `t[i]` only depends on the next two states (`t[i + 1]` and `t[i + 2]`), track just
-   two rolling variables (`next1` and `next2`) during the backward scan instead of an array.
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Top-Down DP (Recursion + Memoization) — O(N) Time, O(N) Space
    // =========================================================================
    public int rob(int[] nums) {
        int n = nums.length;
        int[] t = new int[n];
        Arrays.fill(t, -1);
        return solve(0, n, nums, t);
    }

    private int solve(int i, int n, int[] nums, int[] t) {
        if (i >= n) return 0;
        if (t[i] != -1) return t[i];

        int ans = nums[i];
        ans = Math.max(ans, ans + solve(i + 2, n, nums, t));
        ans = Math.max(ans, solve(i + 1, n, nums, t));

        return t[i] = ans;
    }

    // =========================================================================
    // Approach 2: Bottom-Up DP (Tabulation) — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int rob(int[] nums) {
        int n = nums.length;
        int[] t = new int[n + 1];
        t[n] = 0;
        t[n - 1] = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {
            int ans = nums[i];
            ans = Math.max(ans, ans + t[i + 2]);
            ans = Math.max(ans, t[i + 1]);
            t[i] = ans;
        }

        return t[0];
    }
    */

    // =========================================================================
    // Approach 3: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
    // =========================================================================
    /*
    public int rob(int[] nums) {
        int next1 = 0; // Represents t[i + 1]
        int next2 = 0; // Represents t[i + 2]

        for (int i = nums.length - 1; i >= 0; i--) {
            int curr = Math.max(nums[i] + next2, next1);
            next2 = next1;
            next1 = curr;
        }

        return next1;
    }
    */
}
