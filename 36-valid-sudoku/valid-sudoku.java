class Solution {
    public boolean isValid(char c, int row, int col, char[][] board) {
        // Check row and column
        for (int i = 0; i < 9; i++) {
            if (i != col && board[row][i] == c)
                return false;
            if (i != row && board[i][col] == c)
                return false;
        }
        // Check 3x3 sub-box
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        for (int i = startRow; i < startRow + 3; i++) {
            for (int j = startCol; j < startCol + 3; j++) {
                if ((i != row || j != col) && board[i][j] == c)
                    return false;
            }
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') continue;
                if (!isValid(c, i, j, board))
                    return false;
            }
        }
        return true;
    }
}