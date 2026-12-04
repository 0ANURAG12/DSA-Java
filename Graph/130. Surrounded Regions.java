/**
 * Problem: 130. Surrounded Regions
 * Difficulty: Medium
 * LeetCode Link: https://leetcode.com/problems/surrounded-regions/
 *
 * Approach:
 * 1. Reverse Border Traversal: Instead of checking whether every `'O'` region is completely
 *    surrounded by `'X'`, identify the regions that CANNOT be captured—any `'O'` connected
 *    to the grid's outer boundary.
 * 2. Mark Safe Regions with `'#'`:
 *    - Scan all four borders (`i == 0`, `j == 0`, `i == n - 1`, `j == m - 1`). Whenever an `'O'`
 *      is found, launch a DFS to mark it and all 4-directionally connected `'O'` cells as `'#'`.
 * 3. Final In-Place Pass:
 *    - Iterate through the entire board once more:
 *      - Restore every `'#'` back to `'O'` (unsurrounded/safe cells).
 *      - Convert every remaining `'O'` (and `'X'`) to `'X'` (captured surrounded regions).
 *
 * Time Complexity: O(N * M) — each cell is visited at most once during DFS and once in the final scan.
 * Space Complexity: O(N * M) — worst-case recursion stack depth if the entire board is filled with `'O'`s.
 */

class Solution {
    int n, m;
    int[][] dir = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

    public void solve(char[][] board) {
        this.n = board.length;
        this.m = board[0].length;

        // Step 1: Mark all border-connected 'O' cells as safe ('#')
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if ((i == 0 || j == 0 || i == n - 1 || j == m - 1) && board[i][j] == 'O') {
                    dfs(board, i, j);
                }
            }
        }

        // Step 2: Restore '#' to 'O' and flip all remaining surrounded 'O's to 'X'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == '#') {
                    board[i][j] = 'O';
                } else {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(char[][] board, int i, int j) {
        board[i][j] = '#';

        for (int[] d : dir) {
            int ni = i + d[0];
            int nj = j + d[1];

            if (ni >= 0 && nj >= 0 && ni < n && nj < m && board[ni][nj] == 'O') {
                dfs(board, ni, nj);
            }
        }
    }
}
