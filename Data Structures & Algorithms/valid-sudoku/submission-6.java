class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<String, Set<Character>> gmap = new HashMap<>();
        for (int r = 0; r < 9; r++) {
            Set<Character> rset = new HashSet<>();
            Set<Character> cset = new HashSet<>();
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    if (!rset.add(board[r][c]))
                        return false;

                    if (!gmap.computeIfAbsent(r / 3 + "" + c / 3, k -> new HashSet<>())
                            .add(board[r][c]))
                        return false;
                }

                if (board[c][r] != '.' && !cset.add(board[c][r]))
                    return false;
            }
        }
        return true;
    }
}
