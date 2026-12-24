class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        List<String> board = new ArrayList<>();

        //empty board
        for (int i = 0; i < n; i++) {
            StringBuilder col = new StringBuilder(); //""
            for (int j = 0; j < n; j++) {
                col.append('.');
            }
            board.add(col.toString());
        }

        nQueens(res, board, 0, n);

        return res;
    }

    public void nQueens(List<List<String>> res, List<String> board, int col, int n) {

        if(col == n) {
            res.add(new ArrayList<>(board));
            return;
        }
        
        for (int i = 0; i < n; i++) {
            if (isSafe(board, i, col, n)) {
                char[] arr = board.get(i).toCharArray();
                arr[col] = 'Q';
                board.set(i, new String(arr)); 
                nQueens(res, board, col+1, n);
                arr[col] = '.';
                board.set(i, new String(arr));
            }
        }
    }

    public boolean isSafe(List<String> board, int r, int c, int n) {
        //left-up diagonal
        for (int i = r - 1, j = c - 1; i >= 0 && j >= 0; i--, j--) {
            if (board.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        //bottom-left diag
        for (int i = r+1, j = c - 1; i < n && j >= 0; i++, j--) {
            if (board.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        for (int j = c - 1; j >= 0; j--) {
            if (board.get(r).charAt(j) == 'Q') {
                return false;
            }
        }

        return true;
    }
}