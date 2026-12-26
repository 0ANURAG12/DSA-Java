/**
- Problem: 3842. Toggle Light Bulbs
- Difficulty: Easy
- LeetCode Link: https://leetcode.com/problems/toggle-light-bulbs/
 *
- Approach 1: Fixed-Size Frequency Array (Odd-Count Parity) — Optimal O(N) Time, O(1) Space
- 1. Key Insight:
-    - All bulbs start OFF (`0`). Every occurrence of bulb number `b` toggles its state.
-    - A bulb ends up ON if and only if it is toggled an **odd** number of times (`freq[b] % 2 != 0`).
- 2. Count Toggles:
-    - Since bulb numbers are bounded by `[1, 100]`, allocate an `int[101]` frequency array
-      and increment `freq[bulb]++` for each element in `bulbs`.
- 3. Collect Sorted Result:
-    - Iterate `i` from `0` to `100` in ascending order and add `i` to the result list whenever
-      `freq[i] % 2 != 0`. Scanning in order guarantees the output is already sorted.
 *
- Time Complexity: O(N + 101) ≈ O(N) — one pass over `bulbs` and one fixed pass over `0..100`.
- Space Complexity: O(1) — auxiliary `freq` array has a fixed size of 101 (excluding output list).
 *
- Alternative Approach: Boolean Toggle Array — O(N) Time, O(1) Space
- - Instead of counting full integer frequencies, keep a `boolean[] on = new boolean[101]`
-   and flip `on[bulb] = !on[bulb]` on each encounter, then collect indices `1..100` where `on[i]` is `true`.
- - Time Complexity: O(N)
- - Space Complexity: O(1)
 */

class Solution {
    // =========================================================================
    // Approach 1: Fixed-Size Frequency Array (Your Implementation)
    // =========================================================================
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[101];

        for (Integer bulb : bulbs) {
            freq[bulb]++;
        }

        for (int i = 0; i < 101; i++) {
            if (freq[i] % 2 != 0) {
                list.add(i);
            }
        }

        return list;
    }

    // =========================================================================
    // Approach 2: Boolean Toggle Array — O(N) Time, O(1) Space
    // =========================================================================
    /*
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                list.add(i);
            }
        }

        return list;
    }
    */
}
