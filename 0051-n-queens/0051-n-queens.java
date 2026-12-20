class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        List<String> board = new ArrayList<>();

        //empty board
        for(int i = 0; i<n; i++) {
            StringBuilder row = new StringBuilder();
            for(int j = 0; j<n; j++) {
                row.append('.');
            }
            board.add(row.toString());
        }

        nQueens(res, board, 0, n);

        return res;
    }

    public void nQueens(List<List<String>> res, List<String> board, int row, int n) {
        if(row == n) {
            res.add(new ArrayList<>(board));
            return;
        }

        for(int j = 0; j<n; j++) {
            if(isSafe(board, row, j, n)) {
                char[] arr = board.get(row).toCharArray();
                arr[j] = 'Q';
                board.set(row, new String(arr));
                
                nQueens(res, board, row+1, n);

                arr[j] = '.';
                board.set(row, new String(arr));
            }
        }
    }

    public boolean isSafe(List<String> board, int row, int col, int n) {
        for(int i = 0; i<row; i++) {
            if(board.get(i).charAt(col) == 'Q') {
                return false;
            }
        }

        //left diagonal
        for(int i = row-1, j = col-1; i>=0 && j>=0; i--, j--) {
            if(board.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        //right diagonal
        for(int i = row-1, j = col+1; i>=0 && j<n; i--, j++) {
            if(board.get(i).charAt(j) == 'Q') {
                return false;
            }
        }

        return true;
    }
}