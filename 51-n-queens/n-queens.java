class Solution {
    public boolean isPlaceable(int x, int y, List<String> board, int n) {
        int row = x, col = y;
        while (row >= 0) {
            if (board.get(row).charAt(col) == 'Q')
                return false;
            row--;
        }

        row = x;
        col = y;
        while (row >= 0 && col >= 0) {
            if (board.get(row).charAt(col) == 'Q')
                return false;
            row--;
            col--;
        }
        row = x;
        col = y;
        while (row >= 0 && col < n) {
            if (board.get(row).charAt(col) == 'Q')
                return false;
            row--;
            col++;
        }

        return true;
    }

    public List<List<String>> func(int row, int n, List<List<String>> board, List<String> list) {
        if (row == n) {
            board.add(new ArrayList<>(list));
            return board;
        }

        for (int col = 0; col < n; col++) {
            if (isPlaceable(row, col, list, n)) {
                StringBuilder sb = new StringBuilder(list.get(row));

                sb.setCharAt(col, 'Q');
                list.set(row, sb.toString());

                func(row + 1, n, board, list);

                sb.setCharAt(col, '.');
                list.set(row, sb.toString());
            }
        }

        return board;
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> board = new ArrayList<>();
        List<String> list = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        for (int i = 0; i < n; i++) {
            str.append('.');
        }
        for (int i = 0; i < n; i++) {
            list.add(str.toString());
        }

        return func(0, n, board, list);
    }
}