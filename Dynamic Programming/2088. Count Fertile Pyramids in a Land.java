/**
- Problem: 2088. Count Fertile Pyramids in a Land
- Difficulty: Hard
- LeetCode Link: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/
 *
- Approach 1: 2D Dynamic Programming + Grid Row Reversal — Optimal O(M * N) Time, O(M * N) Space
- 1. Symmetry Reduction (Inverted vs. Upright Pyramids):
-    - Notice that an upright pyramid is simply an inverted pyramid if the grid's rows are
-      flipped vertically (`reversed[i] = grid[rows - 1 - i]`).
-    - Write a single helper `countInvertedPyramids` and call it twice: once on the original
-      `grid` (counts inverted pyramids) and once on `reversed` (counts upright pyramids).
- 2. DP State Definition:
-    - Let `dp[i][j]` (stored in a cloned `grid` copy) represent the maximum height of an
-      inverted pyramid whose bottom apex is at cell `(i, j)`.
- 3. Transition & Counting:
-    - Iterate `i` from `1` to `rows - 1` and `j` from `1` to `cols - 2` (border cells cannot
-      form pyramids of height >= 2).
-    - If `grid[i][j] == 1` and the cell directly above it is fertile (`grid[i - 1][j] >= 1`),
-      the pyramid can extend upward only as far as both upper-diagonal wings support:
-      `grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1`.
-    - A pyramid of height `h` with apex `(i, j)` contributes `h - 1` valid pyramids (heights `2..h`),
-      so add `grid[i][j] - 1` to `result`.
 *
- Time Complexity: O(M * N) — two passes over the `M x N` matrix (`countInvertedPyramids` runs twice).
- Space Complexity: O(M * N) — cloning the `M x N` grid inside `countInvertedPyramids` avoids mutating the caller's input (can be reduced to O(N) using two rolling 1D rows).
 *
- Alternative Approach: Space-Optimized 1D Rolling Row DP — O(M * N) Time, O(N) Space
- - Since `dp[i][j]` depends exclusively on the immediately preceding row `i - 1`, maintain only
-   two 1D arrays (`prevRow` and `currRow`) of length `N` instead of cloning the full `M x N` matrix.
- - Swap `prevRow = currRow` at the end of each row iteration, achieving O(N) auxiliary space.
- - Time Complexity: O(M * N)
- - Space Complexity: O(N)
 */

class Solution {
    // =========================================================================
    // Approach 1: 2D DP with Grid Row Reversal (Your Implementation)
    // =========================================================================
    private int countInvertedPyramids(int[][] original) {
        int rows = original.length;
        int cols = original[0].length;

        int[][] grid = new int[rows][];
        for (int i = 0; i < rows; i++) {
            grid[i] = original[i].clone();
        }

        int result = 0;

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) {
                // Can grid[i][j] be the apex of an inverted pyramid?
                if (grid[i][j] == 1 && grid[i - 1][j] >= 1) {
                    grid[i][j] = Math.min(grid[i - 1][j - 1], grid[i - 1][j + 1]) + 1;
                    result += grid[i][j] - 1;
                }
            }
        }

        return result;
    }

    public int countPyramids(int[][] grid) {
        // Count inverted pyramids on original grid
        int result = countInvertedPyramids(grid);

        // Flip rows vertically so upright pyramids become inverted pyramids
        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }

        result += countInvertedPyramids(reversed);

        return result;
    }

    // =========================================================================
    // Approach 2: Space-Optimized 1D Rolling Row DP — O(M * N) Time, O(N) Space
    // =========================================================================
    /*
    private int countInvertedSpaceOpt(int[][] grid, boolean reverseRows) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] prev = new int[cols];
        int result = 0;

        for (int r = 0; r < rows; r++) {
            int rowIdx = reverseRows ? (rows - 1 - r) : r;
            int[] curr = grid[rowIdx].clone();

            if (r > 0) {
                for (int j = 1; j < cols - 1; j++) {
                    if (curr[j] == 1 && prev[j] >= 1) {
                        curr[j] = Math.min(prev[j - 1], prev[j + 1]) + 1;
                        result += curr[j] - 1;
                    }
                }
            }
            prev = curr;
        }

        return result;
    }

    public int countPyramids(int[][] grid) {
        return countInvertedSpaceOpt(grid, false) + countInvertedSpaceOpt(grid, true);
    }
    */
}
