/**
- Problem: 91. Decode Ways
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/decode-ways/
 *
- Approach 1: Top-Down Dynamic Programming (Recursion + Memoization) — O(N) Time, O(N) Space
- 1. State Definition:
-    - Let `solve(s, i, t)` represent the total number of valid ways to decode the suffix
-      `s[i..n-1]`.
- 2. Base Case & Memoization Check:
-    - If `i >= n`, we have successfully decoded the entire string—return `1` valid way.
-    - If `t[i] != -1`, return the cached result for index `i` in O(1) time.
- 3. Single-Digit & Two-Digit Transitions:
-    - Parse the single digit at `i`: `idx = s.charAt(i) - '0'`.
-    - If `idx == 0`, no valid mapping starts with `'0'`, so `ans` stays `0`.
-    - Otherwise (`1 <= idx <= 9`):
-      - Single-digit decode: advance by 1 -> `ans += solve(s, i + 1, t)`.
-      - Two-digit decode (if `i + 1 < n`): combine with `s.charAt(i + 1)` to form `idx * 10 + (s.charAt(i + 1) - '0')`.
-        If `1 <= idx <= 26`, advance by 2 -> `ans += solve(s, i + 2, t)`.
-    - Cache and return `t[i] = ans`.
 *
- Time Complexity: O(N) — each index `i` from `0` to `n - 1` is computed once and cached.
- Space Complexity: O(N) — `t` array of size `N` plus O(N) recursion call stack depth.
 *
- Approach 2: Bottom-Up Dynamic Programming (Tabulation) — O(N) Time, O(N) Space
- 1. Table Setup:
-    - Allocate `t` of size `n + 1`, where `t[i]` stores the number of ways to decode `s[i..n-1]`.
-    - Base case: `t[n] = 1` (one empty way to finish decoding at the end).
- 2. Reverse Iteration (`i = n - 1` down to `0`):
-    - For non-zero `s.charAt(i)`, add `t[i + 1]` for the single-digit decode, and if `i + 1 < n`
-      and the two-digit value is in `[1, 26]`, add `t[i + 2]`.
-    - Return `t[0]`.
 *
- Time Complexity: O(N) — single backward loop of `N` iterations.
- Space Complexity: O(N) — `t` array of size `N + 1` (eliminates recursion stack overhead).
 *
- Alternative Approach: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
- - Since `t[i]` only depends on `t[i + 1]` and `t[i + 2]`, replace the `t` array with two
-   rolling variables (`next1` and `next2`).
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Top-Down DP (Recursion + Memoization) — O(N) Time, O(N) Space
    // =========================================================================
    public int numDecodings(String s) {
        int[] t = new int[s.length()];
        Arrays.fill(t, -1);
        return solve(s, 0, t);
    }

    private int solve(String s, int i, int[] t) {
        int n = s.length();
        if (i >= n) return 1;
        if (t[i] != -1) return t[i];

        int ans = 0;
        int idx = s.charAt(i) - '0';

        if (idx > 0 && idx <= 26) {
            if (i + 1 < n) {
                idx = idx * 10 + s.charAt(i + 1) - '0';
                if (idx > 0 && idx <= 26) {
                    ans += solve(s, i + 2, t);
                }
            }
            ans += solve(s, i + 1, t);
        }

        return t[i] = ans;
    }

    // =========================================================================
    // Approach 2: Bottom-Up DP (Tabulation) — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int numDecodings(String s) {
        int n = s.length();
        int[] t = new int[n + 1];
        t[n] = 1;

        for (int i = n - 1; i >= 0; i--) {
            int ans = 0;
            int idx = s.charAt(i) - '0';

            if (idx > 0 && idx <= 26) {
                if (i + 1 < n) {
                    idx = idx * 10 + s.charAt(i + 1) - '0';
                    if (idx > 0 && idx <= 26) {
                        ans += t[i + 2];
                    }
                }
                ans += t[i + 1];
            }
            t[i] = ans;
        }

        return t[0];
    }
    */

    // =========================================================================
    // Approach 3: Bottom-Up Space-Optimized DP — Optimal O(N) Time, O(1) Space
    // =========================================================================
    /*
    public int numDecodings(String s) {
        int n = s.length();
        int next1 = 1; // Represents t[i + 1]
        int next2 = 0; // Represents t[i + 2]

        for (int i = n - 1; i >= 0; i--) {
            int curr = 0;
            int digit = s.charAt(i) - '0';

            if (digit > 0) {
                curr += next1;
                if (i + 1 < n) {
                    int twoDigit = digit * 10 + (s.charAt(i + 1) - '0');
                    if (twoDigit <= 26) {
                        curr += next2;
                    }
                }
            }

            next2 = next1;
            next1 = curr;
        }

        return next1;
    }
    */
}
