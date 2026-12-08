/**
- Problem: 2256. Minimum Average Difference
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/minimum-average-difference/
 *
- Approach 1: Running Prefix Sum (Space-Optimized) — Optimal O(N) Time, O(1) Space
- 1. Compute Total Sum:
-    - Calculate `totalSum` across all elements using a `long` to prevent 32-bit integer
-      overflow (since `n <= 10^5` and `nums[i] <= 10^5`, total sum can reach `10^10`).
- 2. Single-Pass Split Evaluation:
-    - Maintain a running `prefixSum` from index `0` to `n - 1`.
-    - At each index `i`, the left subarray has `i + 1` elements with integer average
-      `leftAvg = prefixSum / (i + 1)`.
-    - The right subarray has `n - i - 1` elements with sum `totalSum - prefixSum`. When
-      `i == n - 1`, the right side has `0` elements, so `rightAvg = 0` per problem rules.
-    - Compute `diff = Math.abs(leftAvg - rightAvg)`. Update `minDiff` and `idx` only when
-      `diff < minDiff` (strict inequality ensures the smallest index wins on ties).
 *
- Time Complexity: O(N) — one pass to compute `totalSum` and one pass to evaluate all split indices.
- Space Complexity: O(1) — uses only constant extra variables (`totalSum`, `prefixSum`, `minDiff`, `idx`).
 *
- Alternative Approach: Precomputed Prefix & Suffix Sum Arrays — O(N) Time, O(N) Space
- - Build two `long[]` arrays: `prefix[i]` storing the sum of `nums[0..i]` and `suffix[i]`
-   storing the sum of `nums[i..n-1]`.
- - Iterate `i` from `0` to `n - 1` and compute `leftAvg = prefix[i] / (i + 1)` and
-   `rightAvg = (i == n - 1) ? 0 : suffix[i + 1] / (n - i - 1)`.
- - Time Complexity: O(N) — three linear passes.
- - Space Complexity: O(N) — stores two auxiliary arrays of size `N`.
 */

class Solution {
    // =========================================================================
    // Approach 1: Running Prefix Sum — Optimal O(N) Time, O(1) Space
    // =========================================================================
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);
            long rightAvg = (n - i - 1 > 0) ? (totalSum - prefixSum) / (n - i - 1) : 0;
            long diff = Math.abs(leftAvg - rightAvg);

            if (minDiff > diff) {
                minDiff = diff;
                idx = i;
            }
        }

        return idx;
    }

    // =========================================================================
    // Approach 2: Prefix & Suffix Sum Arrays — O(N) Time, O(N) Space
    // =========================================================================
    /*
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        suffix[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] + nums[i];
        }

        long minDiff = Long.MAX_VALUE;
        int idx = -1;

        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : suffix[i + 1] / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                idx = i;
            }
        }

        return idx;
    }
    */
}
