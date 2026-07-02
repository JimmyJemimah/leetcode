import java.util.*;

class Solution {

    List<List<String>> answer = new ArrayList<>();
    int n;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, 0, 0, 0, board);

        return answer;
    }

    private void solve(int row, int cols, int diag1, int diag2, char[][] board) {

        if (row == n) {
            List<String> temp = new ArrayList<>();

            for (char[] r : board) {
                temp.add(new String(r));
            }

            answer.add(temp);
            return;
        }

        int available = ((1 << n) - 1) & ~(cols | diag1 | diag2);

        while (available != 0) {

            int position = available & -available;

            available -= position;

            int col = Integer.numberOfTrailingZeros(position);

            board[row][col] = 'Q';

            solve(
                    row + 1,
                    cols | position,
                    (diag1 | position) << 1,
                    (diag2 | position) >> 1,
                    board
            );

            board[row][col] = '.';
        }
    }
}