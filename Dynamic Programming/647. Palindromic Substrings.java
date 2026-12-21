/**
- Problem: 647. Palindromic Substrings
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/palindromic-substrings/
 *
- Approach 1: Top-Down Dynamic Programming (Recursion + Memoization) — O(N^2) Time, O(N^2) Space
- 1. State Definition:
-    - Use a 2D `Boolean[][] t` table where `t[i][j]` caches whether substring `s[i..j]` is a
-      palindrome (`null` = uncomputed, `true` / `false` = cached result).
- 2. Pairwise Substring Enumeration:
-    - Loop through every start index `i` (`0..n-1`) and end index `j` (`i..n-1`).
-    - Increment `count` whenever `isPal(i, j, s, t)` returns `true`.
- 3. Recursive Palindrome Check:
-    - Base case: if `i >= j`, return `true` (single character or empty substring).
-    - If `t[i][j] != null`, return the cached value in O(1).
-    - If `s.charAt(i) == s.charAt(j)`, recurse on the inner substring `isPal(i + 1, j - 1)`
-      and store the result in `t[i][j]`; otherwise, cache and return `false`.
 *
- Time Complexity: O(N^2) — there are O(N^2) `(i, j)` pairs, and each state is evaluated at most once.
- Space Complexity: O(N^2) — 2D `Boolean[][] t` memoization table plus O(N) recursion stack depth.
 *
- Approach 2: Expand Around Center (Two Pointers) — Optimal O(N^2) Time, O(1) Space
- 1. Center Enumeration:
-    - Every palindrome mirrors around a center. For each index `i` (`0..n-1`):
-      a) Odd-length palindromes: count the single character `s[i]` (`count++`), then expand
-         outward with `l = i - 1` and `r = i + 1` while `s[l] == s[r]`.
-      b) Even-length palindromes: expand outward from the pair `(i, i + 1)` with `l = i` and
-         `r = i + 1` while `s[l] == s[r]`.
- 2. Early Stop: As soon as `s.charAt(l) != s.charAt(r)`, break out of the loop since no
-    longer palindrome can share that center.
 *
- Time Complexity: O(N^2) — `2N - 1` centers, each expanding at most O(N) steps.
- Space Complexity: O(1) — uses only constant integer pointers (`count`, `l`, `r`).
 */

class Solution {
    // =========================================================================
    // Approach 1: Top-Down DP (Recursion + Memoization) — O(N^2) Time, O(N^2) Space
    // =========================================================================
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

    // =========================================================================
    // Approach 2: Expand Around Center (Two Pointers) — Optimal O(N^2) Time, O(1) Space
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
