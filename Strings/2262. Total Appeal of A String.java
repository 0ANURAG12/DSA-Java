/**
- Problem: 2262. Total Appeal of A String
- Difficulty: Hard
- LeetCode Link: https://leetcode.com/problems/total-appeal-of-a-string/
 *
- Approach: Character Contribution Technique (Left * Right) — Optimal O(N) Time, O(1) Space
- 1. Flip the Perspective (First-Occurrence Contribution):
-    - Instead of iterating over every substring (O(N^2)), count how many substrings each
-      character `s.charAt(i)` is the FIRST occurrence of (preventing double-counting).
- 2. Track Previous Occurrence (`lastSeen`):
-    - Maintain `lastSeen[26]` initialized to `-1` storing the most recent index of each
-      lowercase letter `'a'..'z'`.
-    - For index `i` with `idx = s.charAt(i) - 'a'`:
-      - Left boundary choices (`start`):
-        - If never seen before (`lastSeen[idx] == -1`): `i + 1` choices (`0..i`).
-        - Otherwise: `i - lastSeen[idx]` choices (`lastSeen[idx] + 1 .. i`).
-      - Right boundary choices: `n - i` choices (`i..n-1`).
- 3. Accumulate Total Appeal:
-    - Add `start * (n - i)` to `ans` (using `long` for `n`, `start`, and `ans` to prevent
-      32-bit integer overflow when `n` is up to `10^5`).
-    - Update `lastSeen[idx] = i`.
 *
- Time Complexity: O(N) — single linear pass over the string of length `N`.
- Space Complexity: O(1) — fixed-size `int[26]` array for lowercase English letters.
 */

class Solution {
    public long appealSum(String s) {
        long ans = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long n = s.length();

        for (int i = 0; i < n; i++) {
            long start = i + 1;
            int idx = s.charAt(i) - 'a';

            if (lastSeen[idx] != -1) {
                start = i - lastSeen[idx];
            }

            ans += start * (n - i);
            lastSeen[idx] = i;
        }

        return ans;
    }
}
