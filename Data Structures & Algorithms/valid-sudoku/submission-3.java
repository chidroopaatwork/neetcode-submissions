class Solution {
    public boolean isValidSudoku(char[][] board) {
        //parsing rows
        for (int i = 0 ; i < 9 ; i ++){
            Set<Character> rowDupes = new HashSet<>();
            for (int j = 0; j < 9 ; j++) {
                if (!rowDupes.add(board[i][j]) && !(board[i][j] == '.')) {
                    return false;
                }
            }
        }

        //parsing columns
        for (int i = 0 ; i < 9 ; i ++){
            Set<Character> columnDupes = new HashSet<>();
            for (int j = 0; j < 9 ; j++) {
                if (!columnDupes.add(board[j][i]) && !(board[j][i] == '.')) {
                    return false;
                }
            }
        }

        //parsing boxes
        for (int box = 0; box < 9; box++) {
            Set<Character> boxDupes = new HashSet<>();
            for (int k = 0; k < 9; k++) {
                int r = 3 * (box / 3) + k / 3;
                int c = 3 * (box % 3) + k % 3;
                char ch = board[r][c];
                if (ch != '.' && !boxDupes.add(ch)) {
                     return false;
                }
            }
        }

        return true;
    }
}
