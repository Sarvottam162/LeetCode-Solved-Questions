//method 1

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, ans, n);
        return ans;
    }

    private boolean isSafe1(int row, int col, char[][] board, int n) {
        // check upper diagonal
        int duprow = row;
        int dupcol = col;

        while (row >= 0 && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row--;
            col--;
        }

        // check left row
        col = dupcol;
        row = duprow;
        while (col >= 0) {
            if (board[row][col] == 'Q') return false;
            col--;
        }

        // check lower diagonal
        row = duprow;
        col = dupcol;
        while (row < n && col >= 0) {
            if (board[row][col] == 'Q') return false;
            row++;
            col--;
        }

        return true;
    }

    private void solve(int col, char[][] board, List<List<String>> ans, int n) {
        if (col == n) {
            List<String> currentBoard = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                currentBoard.add(new String(board[i]));
            }
            ans.add(currentBoard);
            return;
        }

        for (int row = 0; row < n; row++) {
            if (isSafe1(row, col, board, n)) {
                board[row][col] = 'Q';
                solve(col + 1, board, ans, n);
                board[row][col] = '.';
            }
        }
    }
}


// method - 2
// class Solution {
//     public List<List<String>> solveNQueens(int n) {
//         List<List<String>> ans = new ArrayList<>();
//         char[][] board = new char[n][n];

//         for (int i = 0; i < board.length; i++) {
//             for(int j = 0; j<board[0].length; j++){
//                 board[i][j] = '.';
//             }
//         }
//         //use these to mark as it is occupied
//         int[] leftRow = new int[n];
//         int[] upperDiagonal = new int[2 * n - 1];
//         int[] lowerDiagonal = new int[2 * n - 1];

//         solve(0, board, ans, leftRow, upperDiagonal, lowerDiagonal, n);
//         return ans;
//     }

//     private void solve(int col, char[][] board, List<List<String>> ans,int[] leftRow, int[] upperDiagonal, int[] lowerDiagonal, int n) {

//         if (col == n) {
//             List<String> currentBoard = new ArrayList<>();
//             for (int i = 0; i < n; i++) {
//                 currentBoard.add(new String(board[i]));
//             }
//             ans.add(currentBoard);
//             return;
//         }

//         for (int row = 0; row < n; row++) {
//             if (leftRow[row] == 0 && lowerDiagonal[row + col] == 0
//                 && upperDiagonal[n - 1 + col - row] == 0) {

//                 board[row][col] = 'Q';
//                 leftRow[row] = 1;
//                 lowerDiagonal[row + col] = 1;
//                 upperDiagonal[n - 1 + col - row] = 1;

//                 solve(col + 1, board, ans, leftRow, upperDiagonal, lowerDiagonal, n);

//                 board[row][col] = '.';
//                 leftRow[row] = 0;
//                 lowerDiagonal[row + col] = 0;
//                 upperDiagonal[n - 1 + col - row] = 0;
//             }
//         }
//     }
// }
