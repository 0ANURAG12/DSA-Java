/**
- Problem: 2086. Minimum Number of Food Buckets to Feed the Hamsters
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 *
- Approach 1: Single-Pass Greedy with Index Jumping — Optimal O(N) Time, O(1) Space
- 1. Greedy Choice (Prefer Right Over Left):
-    - Scan the street from left to right (`i = 0` to `n - 1`). Whenever an un-fed hamster (`'H'`)
-      is encountered at index `i`, placing a bucket to its right (`i + 1`) is strictly better
-      than placing it to its left (`i - 1`), because `i - 1` cannot help any future hamster,
-      whereas `i + 1` can simultaneously feed another hamster at `i + 2`.
- 2. Index Jumping:
-    - If `i + 1 < n` and `hamsters.charAt(i + 1) == '.'`: place a bucket at `i + 1` (`count++`).
-      Since this bucket covers both `i` and potentially `i + 2`, jump directly to `i += 3`.
-    - Else if `i - 1 >= 0` and `hamsters.charAt(i - 1) == '.'`: no space on the right, so place
-      a bucket on the left at `i - 1` (`count++`) and advance to `i += 1`.
-    - Else: the hamster at `i` is blocked on both sides (or at an edge with no empty neighbor),
-      making it impossible to feed—return `-1` immediately.
- 3. Skip Empty Spaces: If `hamsters.charAt(i) == '.'`, simply increment `i++`.
 *
- Time Complexity: O(N) — single linear pass over the string of length `N`.
- Space Complexity: O(1) — uses only constant extra integer variables (`count`, `i`, `n`).
 *
- Alternative Approach: Character Array In-Place Bucket Marking (`'B'`) — O(N) Time, O(N) Space
- - Convert `hamsters` to a mutable `char[]` array.
- - For each `'H'` at index `i`:
-   - First check if `i - 1 >= 0 && arr[i - 1] == 'B'` (already fed by a previously placed bucket); if so, continue.
-   - Otherwise, try placing `'B'` at `i + 1` (if `'.'`), else at `i - 1` (if `'.'`), else return `-1`.
- - Time Complexity: O(N) — single pass over the character array.
- - Space Complexity: O(N) — `toCharArray()` allocates an auxiliary array of size `N`.
 */

class Solution {
    // =========================================================================
    // Approach 1: Single-Pass Greedy with Index Jumping — O(N) Time, O(1) Space
    // =========================================================================
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Place food to the right of this hamster; it also covers a hamster at i + 2
                    count++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    // Cannot place on the right, so place on the left
                    count++;
                    i += 1;
                } else {
                    // Hamster has no free adjacent spot
                    return -1;
                }
            } else {
                i++;
            }
        }

        return count;
    }

    // =========================================================================
    // Approach 2: Character Array In-Place Bucket Marking — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket placed to its left
                if (i - 1 >= 0 && arr[i - 1] == 'B') {
                    continue;
                }

                // Prefer placing bucket on the right to potentially share with i + 2
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                } else if (i - 1 >= 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                } else {
                    return -1;
                }
            }
        }

        return count;
    }
    */
}
