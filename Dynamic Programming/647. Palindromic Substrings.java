/**
- Problem: 647. Palindromic Substrings
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/palindromic-substrings/
 *
- Approach 1: Bottom-Up Dynamic Programming (2D Tabulation) — O(N^2) Time, O(N^2) Space
- 1. State Definition:
-    - Use a `boolean[][] t` table where `t[i][j]` is `true` if substring `s[i..j]` is a palindrome.
- 2. Iteration Order:
-    - Iterate `i` backward (`n - 1` down to `0`) and `j` forward (`i` to `n - 1`) so the inner
-      subproblem `t[i + 1][j - 1]` is already computed before evaluating `t[i][j]`.
- 3. Transition:
-    - Substring `s[i..j]` is a palindrome when `s.charAt(i) == s.charAt(j)` AND either:
-      - `j - i <= 2` (lengths 1, 2, or 3 only need matching outer characters), OR
-      - `t[i + 1][j - 1]` is `true` (the inner substring is already a palindrome).
-    - Mark `t[i][j] = true` and increment `count++`.
 *
- Time Complexity: O(N^2) — nested loops visit each `(i, j)` pair with `i <= j` once in O(1) time.
- Space Complexity: O(N^2) — 2D `boolean[][] t` table of size `N x N`.
 *
- Approach 2: Top-Down Dynamic Programming (Recursion + Memoization) — O(N^2) Time, O(N^2) Space
- - Use a `Boolean[][] t` memo table and recursively verify `isPal(i + 1, j - 1)` when outer
-   characters match. Same asymptotic complexity, but uses O(N) recursion stack overhead.
 *
- Approach 3: Expand Around Center (Two Pointers) — Optimal O(N^2) Time, O(1) Space
- - Treat each index `i` (odd length) and each gap `(i, i + 1)` (even length) as a palindrome
-   center, expanding outward while `s.charAt(l) == s.charAt(r)` and incrementing `count`.
- - Time Complexity: O(N^2)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Bottom-Up DP (2D Tabulation) — O(N^2) Time, O(N^2) Space
    // =========================================================================
    public int countSubstrings(String s) {
        int n = s.length();

        boolean[][] t = new boolean[n][n];
        int count = 0;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || t[i + 1][j - 1])) {
                    t[i][j] = true;
                    count++;
                }
            }
        }

        return count;
    }

    // =========================================================================
    // Approach 2: Top-Down DP (Recursion + Memoization) — O(N^2) Time, O(N^2) Space
    // =========================================================================
    /*
    public int countSubstrings(String s) {
        int n = s.length();

        Boolean[][] t = new Boolean[n][n];
        for (Boolean[] d : t) {
            Arrays.fill(d, null);
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (isPal(i, j, s, t)) {
                    count++;
                }
            }
        }

        return count;
    }

    private Boolean isPal(int i, int j, String s, Boolean[][] t) {
        if (i >= j) return true;
        if (t[i][j] != null) return t[i][j];

        if (s.charAt(i) == s.charAt(j)) {
            return t[i][j] = isPal(i + 1, j - 1, s, t);
        }

        return t[i][j] = false;
    }
    */

    // =========================================================================
    // Approach 3: Expand Around Center (Two Pointers) — Optimal O(N^2) Time, O(1) Space
    // =========================================================================
    /*
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;

        for (int i = 0; i < n; i++) {
            // Odd-length palindromes centered at i
            count++;
            int l = i - 1;
            int r = i + 1;
            while (l >= 0 && r < n) {
                if (s.charAt(l) == s.charAt(r)) {
                    count++;
                    l--;
                    r++;
                } else {
                    break;
                }
            }

            // Even-length palindromes centered between i and i + 1
            l = i;
            r = i + 1;
            while (l >= 0 && r < n) {
                if (s.charAt(l) == s.charAt(r)) {
                    count++;
                    l--;
                    r++;
                } else {
                    break;
                }
            }
        }

        return count;
    }
    */
}
