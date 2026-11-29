/**
 * Problem: 3411. Maximum Subarray With Equal Products
 * Difficulty: Easy
 * LeetCode Link: https://leetcode.com/problems/maximum-subarray-with-equal-products/
 *
 * Approach:
 * 1. Iterate over every possible starting index `i` of a subarray.
 * 2. Expand the subarray to the right with index `j`, maintaining the running product (`prod`),
 *    running greatest common divisor (`gcdVal`), and running least common multiple (`lcm`).
 * 3. Check if the subarray satisfies `prod == gcdVal * lcm` (product-equivalent property).
 *    - Note: Because `1 <= nums[i] <= 10` and `n <= 100`, `prod` can overflow 32-bit `int`
 *      for long subarrays; however, for any valid subarray of length >= 3, all elements must be
 *      pairwise coprime (except at most 1s), capping valid lengths well before overflow breaks equality.
 *      (Using `long` for `prod`, `gcdVal`, and `lcm` with an early break when `prod > maxPossibleLcm`
 *      is an optional safe-guard against overflow.)
 * 4. Track and return the maximum length `j - i + 1` among all valid subarrays.
 *
 * Time Complexity: O(N^2 * log(max(nums))) — nested loops over all subarrays with Euclidean GCD.
 * Space Complexity: O(1) — only constant extra variables are used.
 */

class Solution {
    public int maxLength(int[] nums) {
        int n = nums.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int prod = 1;
            int gcdVal = 0;
            int lcm = 1;

            for (int j = i; j < n; j++) {
                prod *= nums[j];

                gcdVal = gcd(gcdVal, nums[j]);
                lcm = lcm(lcm, nums[j]);

                if (prod == gcdVal * lcm) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }

        return maxLen;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
}
