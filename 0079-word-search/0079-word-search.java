class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == word.charAt(0)) {
                    if (dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word, int r, int c, int idx) {
        int n = board.length;
        int m = board[0].length;

        if (r < 0 || r >= n || c < 0 || c >= m) {
            return false;
        }

        // Character mismatch or already visited
        if (board[r][c] != word.charAt(idx)) {
            return false;
        }

        // All characters matched
        if (idx == word.length() - 1) {
            return true;
        }

        char temp = board[r][c];
        board[r][c] = '#';

        boolean found = dfs(board, word, r - 1, c, idx + 1) ||
                dfs(board, word, r, c + 1, idx + 1) ||
                dfs(board, word, r + 1, c, idx + 1) ||
                dfs(board, word, r, c - 1, idx + 1);

        board[r][c] = temp;

        return found;
    }
}