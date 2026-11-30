/**
 * Problem: 1357. Apply Discount Every n Orders
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/apply-discount-every-n-orders/
 *
 * Approach:
 * 1. Store product IDs and their corresponding unit prices in a `HashMap` (`mp`) during
 *    initialization (`Cashier` constructor) for O(1) price lookups.
 * 2. Maintain a running counter `customerNumber` to track how many customers have checked out
 *    since the last discount was applied.
 * 3. For each `getBill` call:
 *    - Increment `customerNumber` by 1 and compute the base total `bill` by summing
 *      `price * amount` across all purchased items.
 *    - If `customerNumber == n`, reset `customerNumber` to `0` and apply the percentage
 *      discount using floating-point division: `bill * ((100 - discount) / 100.0)`.
 *
 * Time Complexity:
 * - Constructor: O(P), where P is the number of products.
 * - getBill: O(K), where K is the number of items in the current customer's cart.
 * Space Complexity: O(P) — for storing the product-to-price mapping.
 */

import java.util.*;

class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> mp = new HashMap<>();
    int customerNumber = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            mp.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerNumber += 1;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += mp.get(product[i]) * amount[i];
        }

        if (customerNumber == n) {
            customerNumber = 0;
            bill = bill * ((100 - discount) / 100.0); // Use 100.0 for floating-point division
        }

        return bill;
    }
}
