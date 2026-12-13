class Solution {
    public boolean exist(char[][] board, String word) {
        boolean visited[][] = new boolean[board.length][board[0].length];

        char[] str = word.toCharArray();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (board[i][j] == str[0]) {
                    if (dfs(board, str, i, j, 0, visited)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, char[] str, int r, int c, int idx, boolean visited[][]) {
        //base case
        if(idx == str.length) {
            return true;
        }

        int rows = board.length;
        int cols = board[0].length;

        //out of bound
        if(r < 0 || r >= rows || c < 0 || c >= cols) {
            return false;
        }

        if(visited[r][c] || board[r][c] != str[idx]) {
            return false;
        }

        visited[r][c] = true;

        boolean up = dfs(board, str, r-1, c, idx+1, visited); //up
        boolean right = dfs(board, str, r, c+1, idx+1, visited); //right
        boolean down = dfs(board, str, r+1, c, idx+1, visited); //down
        boolean left = dfs(board, str, r, c-1, idx+1, visited); //left

        visited[r][c] = false;

        return (up || right || down || left);
    }
}