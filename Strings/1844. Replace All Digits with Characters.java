/**
- Problem: 1844. Replace All Digits with Characters
- Difficulty: Easy
- LeetCode Link: https://leetcode.com/problems/replace-all-digits-with-characters/
 *
- Approach 1: StringBuilder In-Place Character Replacement
- 1. Edge Case Guard:
-    - If `s.length() == 1`, there are no odd-indexed digits to replace—return `s` directly.
- 2. Mutable String Initialization:
-    - Wrap `s` in a `StringBuilder` (`str`) so odd indices can be updated in O(1) time without
-      creating intermediate immutable `String` objects.
- 3. Odd-Index Shift Transformation:
-    - Iterate `i` from `1` to `n - 1`. At every odd index (`i % 2 != 0`), convert the digit
-      character `s.charAt(i)` to its integer offset `s.charAt(i) - '0'`, add it to the preceding
-      letter `s.charAt(i - 1)`, cast back to `char`, and update `str.setCharAt(i, ...)`.
- 4. Return Final String: Convert `str` back to a `String` via `str.toString()`.
 *
- Time Complexity: O(N) — single linear pass over the string of length `N`.
- Space Complexity: O(N) — `StringBuilder` stores a mutable copy of the `N` characters.
 *
- Alternative Approach: Direct `char[]` Array Manipulation — O(N) Time, O(N) Space (Lower Overhead)
- - Convert `s` to a `char[] arr = s.toCharArray()` and iterate with step size 2 (`i = 1; i < n; i += 2`).
- - Update `arr[i] = (char) (arr[i - 1] + (arr[i] - '0'))` and return `new String(arr)`.
- - Time Complexity: O(N) — skips even indices completely (`N / 2` iterations).
- - Space Complexity: O(N) — avoids `StringBuilder` wrapper object overhead.
 */

class Solution {
    // =========================================================================
    // Approach 1: StringBuilder In-Place Replacement (Your Implementation)
    // =========================================================================
    public String replaceDigits(String s) {
        int n = s.length();
        if (n == 1) return s;

        StringBuilder str = new StringBuilder(s);

        for (int i = 1; i < n; i++) {
            if (i % 2 != 0) {
                str.setCharAt(i, (char) (s.charAt(i - 1) + s.charAt(i) - '0'));
            }
        }

        return str.toString();
    }

    // =========================================================================
    // Approach 2: Direct char[] Array Step-2 Traversal
    // =========================================================================
    /*
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }

        return new String(arr);
    }
    */
}
