/**
- Problem: 2305. Fair Distribution of Cookies
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/fair-distribution-of-cookies/
 *
- Approach 1: Exhaustive Backtracking (1-Indexed Children Array)
- 1. State Definition:
-    - Maintain a 1-indexed array `children` of size `k + 1` (indices `1` to `k`), where
-      `children[j]` tracks the total cookies assigned to the `j`-th child.
-    - Recursively assign the `i`-th cookie bag (`0 <= i < n`) to each child `j` (`1 <= j <= k`).
- 2. Base Case & Minimization:
-    - Once `i >= n`, all cookie bags have been distributed. Scan `children` to find the
-      maximum total cookies held by any single child (`max` unfairness).
-    - Update the global minimum `result = Math.min(result, max)`.
- 3. Backtracking Step:
-    - Add `cookies[i]` to `children[j]`, recurse to `i + 1`, and subtract `cookies[i]` upon
-      returning to restore state before trying the next child `j + 1`.
 *
- Time Complexity: O(K^N) — each of the `N` cookie bags branches into `K` recursive choices (`N <= 8, K <= 8`).
- Space Complexity: O(K + N) — `children` array of size `K + 1` plus recursion call stack depth of `N`.
 *
- Alternative Approach: Backtracking with Symmetry & Branch-and-Bound Pruning
- - Sort `cookies` in descending order so heavy bags prune suboptimal paths early.
- - Skip assigning `cookies[i]` to child `j` if `children[j] + cookies[i] >= result` (cannot beat current best).
- - If `children[j] == 0` after backtracking, `break` out of the loop—all remaining empty children are identical, avoiding redundant symmetric subtrees.
- - Time Complexity: O(K^N) worst-case, but prunes the vast majority of branches in practice.
- - Space Complexity: O(K + N)
 */

class Solution {
    // =========================================================================
    // Approach 1: Exhaustive Backtracking (Your Implementation)
    // =========================================================================
    int result;

    public int distributeCookies(int[] cookies, int k) {
        int n = cookies.length;
        result = Integer.MAX_VALUE;
        solve(0, new int[k + 1], cookies, k, n);
        return result;
    }

    private void solve(int i, int[] children, int[] cookies, int k, int n) {
        if (i >= n) {
            int max = 0;
            for (int child : children) {
                max = Math.max(max, child);
            }
            result = Math.min(result, max);
            return;
        }

        for (int j = 1; j <= k; j++) {
            int cookie = cookies[i];
            children[j] += cookie;
            solve(i + 1, children, cookies, k, n);
            children[j] -= cookies[i];
        }
    }

    // =========================================================================
    // Approach 2: Backtracking with Pruning Optimizations (Faster Execution)
    // =========================================================================
    /*
    int minUnfairness;

    public int distributeCookies(int[] cookies, int k) {
        Arrays.sort(cookies);
        for (int l = 0, r = cookies.length - 1; l < r; l++, r--) {
            int temp = cookies[l];
            cookies[l] = cookies[r];
            cookies[r] = temp;
        }

        minUnfairness = Integer.MAX_VALUE;
        backtrack(0, new int[k], cookies, k);
        return minUnfairness;
    }

    private void backtrack(int idx, int[] children, int[] cookies, int k) {
        if (idx == cookies.length) {
            int max = 0;
            for (int c : children) max = Math.max(max, c);
            minUnfairness = Math.min(minUnfairness, max);
            return;
        }

        for (int j = 0; j < k; j++) {
            if (children[j] + cookies[idx] >= minUnfairness) continue;

            children[j] += cookies[idx];
            backtrack(idx + 1, children, cookies, k);
            children[j] -= cookies[idx];

            if (children[j] == 0) break;
        }
    }
    */
}
