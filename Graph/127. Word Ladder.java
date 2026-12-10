/**
- Problem: 127. Word Ladder
- Difficulty: Hard
- LeetCode Link: https://leetcode.com/problems/word-ladder/
 *
- Approach 1: Standard Level-by-Level Breadth-First Search (BFS)
- 1. Graph Modeling (Implicit Unweighted Graph):
-    - Treat every word in `wordList` as a node, with an undirected edge between two words if
-      they differ by exactly one character.
-    - Store `wordList` in a `HashSet<String>` (`set`) for O(1) lookup and in-place visited
-      tracking (removing a word from `set` once enqueued prevents revisiting it).
- 2. Shortest Path via Level-Order BFS:
-    - Initialize a `Queue<String>` with `beginWord` and set `level = 1` (since the transformation
-      sequence length includes `beginWord`).
-    - Process nodes level by level (`size = q.size()`):
-      - Poll `st`. If `st.equals(endWord)`, return `level` immediately—BFS guarantees the first
-        time `endWord` is reached gives the shortest transformation sequence.
-      - Otherwise, mutate each index `i` (`0..L-1`) of `st` across all 26 lowercase letters `'a'..'z'`.
-      - Whenever `nextWord` exists in `set`, enqueue `nextWord` and remove it from `set`.
-    - Increment `level++` after finishing each BFS layer.
- 3. Unreachable Target: If the queue empties without finding `endWord`, return `0`.
 *
- Time Complexity: O(N * L^2) — where `N = wordList.size()` and `L = beginWord.length()`. Each of the `N` words is enqueued at most once; for each word, we try `26 * L` character mutations, and constructing `new String(arr)` + hashing takes O(L) time (`26 * L^2` per word).
- Space Complexity: O(N * L) — `HashSet` and `Queue` store up to `N` strings of length `L`.
 *
- Alternative Approach: Bidirectional BFS — Faster Pruning in Practice
- - First verify `set.contains(endWord)` (if absent, return `0` immediately).
- - Maintain two frontier sets: `beginSet` (starting with `beginWord`) and `endSet` (starting with
-   `endWord`), removing visited words from `wordSet`.
- - At each step, always expand the smaller frontier set (`if (beginSet.size() > endSet.size()) swap`).
-   If any generated `nextWord` is present in the opposite frontier set, return `level + 1`.
- - Time Complexity: O(N * L^2) worst-case, but explores drastically fewer states in practice by meeting in the middle.
- - Space Complexity: O(N * L)
 */

class Solution {
    // =========================================================================
    // Approach 1: Standard Level-by-Level BFS
    // =========================================================================
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> set = new HashSet<>();
        for (String str : wordList) {
            set.add(str);
        }

        Queue<String> q = new LinkedList<>();
        q.offer(beginWord);
        int level = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            while (size-- > 0) {
                String st = q.poll();
                if (st.equals(endWord)) return level;

                char[] arr = st.toCharArray();
                for (int i = 0; i < arr.length; i++) {
                    char temp = arr[i];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == temp) continue;
                        arr[i] = ch;
                        String nextWord = new String(arr);
                        if (set.contains(nextWord)) {
                            q.offer(nextWord);
                            set.remove(nextWord);
                        }
                    }
                    arr[i] = temp;
                }
            }
            level++;
        }

        return 0;
    }

    // =========================================================================
    // Approach 2: Bidirectional BFS — Prunes Search Space from Both Ends
    // =========================================================================
    /*
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return 0;

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        beginSet.add(beginWord);
        endSet.add(endWord);
        wordSet.remove(beginWord);
        wordSet.remove(endWord);

        int level = 1;

        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            // Always expand the smaller frontier to minimize branching
            if (beginSet.size() > endSet.size()) {
                Set<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }

            Set<String> nextSet = new HashSet<>();
            for (String word : beginSet) {
                char[] arr = word.toCharArray();
                for (int i = 0; i < arr.length; i++) {
                    char orig = arr[i];
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        if (ch == orig) continue;
                        arr[i] = ch;
                        String nextWord = new String(arr);

                        if (endSet.contains(nextWord)) {
                            return level + 1;
                        }
                        if (wordSet.contains(nextWord)) {
                            nextSet.add(nextWord);
                            wordSet.remove(nextWord);
                        }
                    }
                    arr[i] = orig;
                }
            }

            beginSet = nextSet;
            level++;
        }

        return 0;
    }
    */
}
