class Solution {
    public boolean isPossible(char[][] board, int row, int col, char c) {
        for (int a = 0; a < 9; a++) {
            if (board[row][a] == c)
                return false;
            if (board[a][col] == c)
                return false;
        }

        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if (board[i][j] == c)
                    return false;
            }
        }

        return true;
    }

    public boolean func(char[][] board, char[] arr) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                if (board[i][j] == '.') {

                    for (int k = 0; k < 9; k++) {
                        char c = arr[k];

                        if (isPossible(board, i, j, c)) {

                            board[i][j] = c;

                            if (func(board, arr))
                                return true;

                            board[i][j] = '.';
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    public void solveSudoku(char[][] board) {
        char[] arr = {'1','2','3','4','5','6','7','8','9'};
        func(board, arr);
    }
}