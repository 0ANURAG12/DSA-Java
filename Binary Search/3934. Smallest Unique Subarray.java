/**
 * Problem: 3934. Smallest Unique Subarray
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/smallest-unique-subarray/
 *
 * Approach:
 * 1. Monotonicity & Binary Search on Answer:
 *    - If a subarray of length `L` appears only once in `nums`, then any longer subarray
 *      containing it also appears only once. This monotonic property allows us to binary search
 *      for the minimum valid subarray length `mid` in the range `[1, n]`.
 * 2. Rolling Hash (Rabin-Karp) + Sliding Window (`check` function):
 *    - Choose a base strictly larger than the maximum value in `nums` (`max(nums) + 1`) so
 *      each element acts like a unique digit in base `base`, computed modulo `1_000_000_007`.
 *    - Precompute `p = base^(size - 1) % MOD` using binary exponentiation.
 *    - Slide a window of fixed length `size` across `nums`, maintaining the polynomial rolling
 *      hash in O(1) per step and counting frequencies in a `HashMap`.
 *    - If any subarray hash has a frequency of `1`, a unique subarray of length `size` exists.
 *
 * Time Complexity: O(N log N) — binary search runs O(log N) iterations, and each `check` scans
 *                  the array in O(N) time.
 * Space Complexity: O(N) — for storing up to `N - size + 1` subarray hashes in the HashMap.
 */

import java.util.*;

class Solution {
    private static final long MOD = 1_000_000_007L;

    // Binary exponentiation
    private long findPower(long a, long exp) {
        if (exp == 0) {
            return 1;
        }

        long half = findPower(a, exp / 2);
        long result = (half * half) % MOD;
        if (exp % 2 == 1) {
            result = (result * a) % MOD;
        }

        return result;
    }

    private boolean check(int[] nums, int size, long base) {
        int n = nums.length;

        long hash = 0;
        Map<Long, Integer> mp = new HashMap<>();

        long p = findPower(base % MOD, size - 1); // O(log(size))

        int i = 0;
        int j = 0;

        while (j < n) { // O(n)
            hash = (hash * base + nums[j]) % MOD;

            if (j - i + 1 < size) {
                j++;
            } else {
                mp.put(hash, mp.getOrDefault(hash, 0) + 1);

                hash = (hash - (p * nums[i]) % MOD + MOD) % MOD;

                i++;
                j++;
            }
        }

        for (int count : mp.values()) {
            if (count == 1) {
                return true;
            }
        }

        return false;
    }

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;

        long base = Arrays.stream(nums).max().getAsInt() + 1L;

        int l = 1;
        int r = n;

        int result = n;

        while (l <= r) { // O(log n)
            int mid = l + (r - l) / 2;

            if (check(nums, mid, base)) {
                result = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return result;
    }
}
