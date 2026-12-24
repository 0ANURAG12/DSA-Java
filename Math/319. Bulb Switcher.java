/**
- Problem: 319. Bulb Switcher
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/bulb-switcher/
 *
- Approach 1: Iterative Perfect Square Counting — O(sqrt(N)) Time, O(1) Space
- 1. Key Mathematical Insight:
-    - Bulb `k` is toggled once for every positive divisor of `k`.
-    - Divisors normally come in pairs `(d, k / d)`, meaning almost every number has an
-      EVEN number of divisors and ends up OFF.
-    - The only numbers with an ODD number of divisors are **perfect squares** (`1, 4, 9, 16, ...`),
-      where `d == k / d` is counted once. Therefore, only perfect-square bulbs remain ON.
- 2. Count Perfect Squares <= `n`:
-    - Start `i = 1` and increment while `i * i <= n`.
-    - When the loop terminates, `i` is the first integer whose square exceeds `n`, so
-      `i - 1` is the exact count of perfect squares in `[1, n]`.
-    - Note: For `n <= 10^9`, `31623^2 = 1,000,014,129` safely fits in a 32-bit `int`.
-      For values near `Integer.MAX_VALUE`, use `(long) i * i <= n` or `i <= n / i` to avoid overflow.
 *
- Time Complexity: O(sqrt(N)) — loops from `1` up to `floor(sqrt(N))`.
- Space Complexity: O(1) — uses only a single loop counter variable.
 *
- Alternative Approach: Direct Square Root Formula — Optimal O(1) Time, O(1) Space
- - The number of perfect squares in `[1, n]` is simply `floor(sqrt(n))`.
- - Return `(int) Math.sqrt(n)` directly.
- - Time Complexity: O(1)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Iterative Perfect Square Counting (Your Implementation)
    // =========================================================================
    public int bulbSwitch(int n) {
        int i = 1;
        while (i * i <= n) {
            i++;
        }
        return i - 1;
    }

    // =========================================================================
    // Approach 2: Direct Square Root Formula — Optimal O(1) Time, O(1) Space
    // =========================================================================
    /*
    public int bulbSwitch(int n) {
        return (int) Math.sqrt(n);
    }
    */
}
