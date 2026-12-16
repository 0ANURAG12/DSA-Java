/**
- Problem: 213. House Robber II
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/house-robber-ii/
 *
- Approach 1: Bottom-Up Dynamic Programming (Two-Pass Linear Reduction) — O(N) Time, O(N) Space
- 1. Break the Circular Constraint:
-    - Because houses `0` and `n - 1` are adjacent in a circle, we cannot rob both of them.
-    - This reduces the circular problem into two independent linear House Robber I subproblems:
-      a) Exclude house `0` -> consider range `[1, n - 1]` (tracked in `t1`).
-      b) Exclude house `n - 1` -> consider range `[0, n - 2]` (tracked in `t2`).
- 2. Base Cases:
-    - If `n == 1`, return `nums[0]`; if `n == 2`, return `Math.max(nums[0], nums[1])`.
-    - Initialize `t1[n - 1] = nums[n - 1]` (last house available) and `t2[n - 1] = 0` (last house excluded).
- 3. Reverse Tabulation:
-    - Fill `t1` from `n - 2` down to `1` and `t2` from `n - 2` down to `0` using the transition:
-      `t[i] = Math.max(nums[i] + t[i + 2], t[i + 1])`.
-    - Return `Math.max(t1[1], t2[0])`.
 *
- Time Complexity: O(N) — two linear backward passes of size `N - 1`.
- Space Complexity: O(N) — two DP arrays (`t1` and `t2`) of size `N`.
 *
- Approach 2: Top-Down Dynamic Programming (Recursion + Memoization) — O(N) Time, O(N) Space
- 1. State Definition:
-    - Run `solve(start, endBound, nums, memo)` twice with separate memoization arrays `t1` and `t2`:
-      - `solve(0, n - 1, nums, t1)` evaluates indices `0..n-2` (excluding last house).
-      - `solve(1, n, nums, t2)` evaluates indices `1..n-1` (excluding first house).
- 2. Recurrence: At index `i`, take `Math.max(nums[i] + solve(i + 2), solve(i + 1))` and cache in `t[i]`.
 *
- Time Complexity: O(N) — each index in both ranges is computed at most once.
- Space Complexity: O(N) — two memoization arrays of size `N` plus O(N) recursion call stack depth.
 *
- Alternative Approach: Space-Optimized Rolling Variables — Optimal O(N) Time, O(1) Space
- - Write a helper `robRange(nums, start, end)` using two rolling variables (`next1`, `next2`)
-   instead of allocating `t1` and `t2` arrays, and return
-   `Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1))`.
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Bottom-Up DP (Two-Pass Tabulation) — O(N) Time, O(N) Space
    // =========================================================================
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 2) return Math.max(nums[0], nums[1]);
        if (n == 1) return nums[0];

        int[] t1 = new int[n];
        int[] t2 = new int[n];

        t1[n - 1] = nums[n - 1];
        t2[n - 1] = 0;

        // Pass 1: Rob houses in range [1, n - 1] (exclude first house)
        for (int i = n - 2; i >= 1; i--) {
            int ans = nums[i];
            if (i + 2 < n) ans = Math.max(ans, ans + t1[i + 2]);
            if (i + 1 < n) ans = Math.max(ans, t1[i + 1]);
            t1[i] = ans;
        }

        // Pass 2: Rob houses in range [0, n - 2] (exclude last house)
        for (int i = n - 2; i >= 0; i--) {
            int ans = nums[i];
            if (i + 2 < n) ans = Math.max(ans, ans + t2[i + 2]);
            if (i + 1 < n) ans = Math.max(ans, t2[i + 1]);
            t2[i] = ans;
        }

        return Math.max(t1[1], t2[0]);
    }

    // =========================================================================
    // Approach 2: Top-Down DP (Recursion + Memoization) — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];

        int[] t1 = new int[n];
        Arrays.fill(t1, -1);
        int[] t2 = new int[n];
        Arrays.fill(t2, -1);

        return Math.max(solve(0, n - 1, nums, t1), solve(1, n, nums, t2));
    }

    private int solve(int i, int n, int[] nums, int[] t) {
        if (i >= n) return 0;
        if (t[i] != -1) return t[i];

        int ans = nums[i];
        if (i + 2 < n) ans = Math.max(ans, ans + solve(i + 2, n, nums, t));
        if (i + 1 < n) ans = Math.max(ans, solve(i + 1, n, nums, t));

        return t[i] = ans;
    }
    */

    // =========================================================================
    // Approach 3: Space-Optimized Rolling Variables — Optimal O(N) Time, O(1) Space
    // =========================================================================
    /*
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        return Math.max(robRange(nums, 0, n - 2), robRange(nums, 1, n - 1));
    }

    private int robRange(int[] nums, int start, int end) {
        int next1 = 0;
        int next2 = 0;

        for (int i = end; i >= start; i--) {
            int curr = Math.max(nums[i] + next2, next1);
            next2 = next1;
            next1 = curr;
        }

        return next1;
    }
    */
}
