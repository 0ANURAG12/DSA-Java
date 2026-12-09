/**
- Problem: 2301. Match Substring After Replacement
- Difficulty: Hard
- LeetCode Link: https://leetcode.com/problems/match-substring-after-replacement/
 *
- Approach 1: Fixed-Size Sliding Window + 2D ASCII Reachability Table — Optimal O(N * M + |mappings|)
- 1. Precompute Character Transformations:
-    - Build a `128 x 128` boolean lookup table `canReach[oldChar][newChar]` covering all standard
-      ASCII characters (`0..127`).
-    - Mark `canReach[map[0]][map[1]] = true` for every rule in `mappings`.
-    - Mark `canReach[c][c] = true` for all characters since any character can stay unchanged
-      (note: transformations are one-step only, not transitive).
- 2. Fixed-Size Sliding Window Verification:
-    - Slide a window `[i, j]` of fixed length `m = sub.length()` across `s` (`0 <= i <= n - m`).
-    - For each window starting at `i`, compare `sub.charAt(k - i)` against `s.charAt(k)` for
-      every `k` from `i` to `j`.
-    - If `canReach[sub.charAt(k - i)][s.charAt(k)]` is `false`, break early and slide the window
-      right (`i++`, `j++`).
-    - If the inner loop completes all `m` characters (`k == j + 1`), return `true` immediately.
- 3. No Valid Window Found: If all windows are exhausted without a match, return `false`.
 *
- Time Complexity: O(N * M + |mappings|) — where `N = s.length()` and `M = sub.length()`. Building the table takes O(|mappings| + 128), and checking up to `N - M + 1` windows takes at most O(M) each with O(1) array lookups.
- Space Complexity: O(1) — the `128 x 128` boolean matrix uses fixed constant space (`16,384` booleans).
 *
- Alternative Approach: HashMap of Character Sets — O(N * M + |mappings|) Time, O(Σ^2) Space
- - Instead of a fixed ASCII matrix, store mappings in a `Map<Character, Set<Character>>`
-   (useful if the character set were arbitrary Unicode rather than ASCII).
- - For each window start `i`, verify for every `offset` in `0..M-1` that `sub[offset] == s[i + offset]`
-   or `map.getOrDefault(sub[offset], Collections.emptySet()).contains(s[i + offset])`.
- - Time Complexity: O(N * M + |mappings|) — slightly higher constant factor due to hashing/autoboxing.
- - Space Complexity: O(U) — where `U <= 128^2` is the number of unique mapping pairs.
 */

class Solution {
    // =========================================================================
    // Approach 1: Fixed-Size Sliding Window + 2D ASCII Lookup Table
    // =========================================================================
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();

        // Precompute valid single-step character replacements for ASCII characters
        boolean[][] canReach = new boolean[128][128];
        for (char[] map : mappings) {
            canReach[map[0]][map[1]] = true;
        }
        for (int c = 0; c < 128; c++) {
            canReach[c][c] = true;
        }

        // Slide a window of size sub.length() across s
        int i = 0;
        int j = sub.length() - 1;

        while (j < n) {
            int k = i;
            for (; k <= j; k++) {
                if (!canReach[sub.charAt(k - i)][s.charAt(k)]) {
                    break;
                }
            }
            if (k == j + 1) {
                return true;
            }
            j++;
            i++;
        }

        return false;
    }

    // =========================================================================
    // Approach 2: HashMap of Allowed Replacement Sets
    // =========================================================================
    /*
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character, Set<Character>> allowed = new HashMap<>();
        for (char[] map : mappings) {
            allowed.computeIfAbsent(map[0], k -> new HashSet<>()).add(map[1]);
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                if (subChar != sChar && (!allowed.containsKey(subChar) || !allowed.get(subChar).contains(sChar))) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }

        return false;
    }
    */
}
