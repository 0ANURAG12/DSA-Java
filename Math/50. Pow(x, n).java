/**
- Problem: 50. Pow(x, n)
- Difficulty: Medium
- LeetCode Link: https://leetcode.com/problems/powx-n/
 *
- Approach 1: Recursive Binary Exponentiation (Fast Power)
- 1. Handle Integer Overflow: Convert `n` to a `long` (`N = n`). When `n = Integer.MIN_VALUE`
-    (`-2^31`), negating it as a 32-bit `int` causes overflow since `Integer.MAX_VALUE` is `2^31 - 1`.
- 2. Handle Negative Exponents: If `N < 0`, transform the problem using `x^(-N) = 1.0 / x^N`
-    by negating `N` (`N = -N`).
- 3. Divide and Conquer (`fastPow`):
-    - Base Case: Any number raised to `0` returns `1.0`.
-    - Recursively compute `half = fastPow(x, n / 2)`.
-    - If `n` is even: `x^n = half * half`.
-    - If `n` is odd: `x^n = x * half * half`.
 *
- Time Complexity: O(log |n|) — the exponent `N` is halved at every recursive step.
- Space Complexity: O(log |n|) — recursion call stack depth proportional to `log2(|n|)`.
 *
- Alternative Approach: Iterative Binary Exponentiation — O(1) Space
- - Represent the exponent `N` in binary and iterate while `N > 0`:
-   - Whenever the current least significant bit is `1` (`(N & 1) == 1`), multiply `ans` by `currentProduct`.
-   - Square `currentProduct` (`currentProduct *= currentProduct`) and right-shift `N` (`N >>= 1`).
- - Time Complexity: O(log |n|)
- - Space Complexity: O(1) — eliminates recursion stack overhead completely.
 */

class Solution {
    // =========================================================================
    // Approach 1: Recursive Binary Exponentiation
    // =========================================================================
    public double myPow(double x, int n) {
        long N = n;

        if (N < 0) {
            return 1.0 / fastPow(x, -N);
        }

        return fastPow(x, N);
    }

    private double fastPow(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half = fastPow(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    // =========================================================================
    // Approach 2: Iterative Binary Exponentiation — O(1) Space
    // =========================================================================
    /*
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            x = 1.0 / x;
            N = -N;
        }

        double ans = 1.0;
        double currentProduct = x;

        while (N > 0) {
            if ((N & 1) == 1) {
                ans *= currentProduct;
            }
            currentProduct *= currentProduct;
            N >>= 1;
        }

        return ans;
    }
    */
}
