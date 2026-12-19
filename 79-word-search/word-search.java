class Solution {
    public boolean func(int ind, int i, int j, char[][] board, String word) {
        if (board[i][j] == '-' || board[i][j] != word.charAt(ind))
            return false;
        if (ind == word.length()-1)
            return true;

        board[i][j] = '-';
        boolean ans = false;
        if (i - 1 >= 0)
            ans = (ans || func(ind + 1, i - 1, j, board, word));
        if (i + 1 < board.length)
            ans = (ans || func(ind + 1, i + 1, j, board, word));
        if (j - 1 >= 0)
            ans = (ans || func(ind + 1, i, j - 1, board, word));
        if (j + 1 < board[0].length)
            ans = (ans || func(ind + 1, i, j + 1, board, word));
        board[i][j] = word.charAt(ind);
        return ans;
    }

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (word.charAt(0) == board[i][j]) {
                     if(func(0, i, j, board, word)){
                        return true;
                     }
                }
            }
        }
        return false;
    }
}