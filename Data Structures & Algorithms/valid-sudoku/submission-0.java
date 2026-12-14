class Solution {
    public boolean isValidSudoku(char[][] board) {
          HashSet<String> seen = new HashSet<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {

                if (board[r][c] == '.') {
                    continue;
                }

                String row = "row" + r + board[r][c];
                String col = "col" + c + board[r][c];

                String box = "box" + (r / 3) + (c / 3) + board[r][c];

                if (seen.contains(row) ||
                    seen.contains(col) ||
                    seen.contains(box)) {
                    return false;
                }

                seen.add(row);
                seen.add(col);
                seen.add(box);
            }
        }

        return true;
    }
}
        
    

