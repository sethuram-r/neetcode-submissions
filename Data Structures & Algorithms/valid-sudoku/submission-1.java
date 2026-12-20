class Solution {
    public boolean isValidSudoku(char[][] board) {
        for (int r = 0; r < 9; r++) {
            Set<Character> rset = new HashSet<>();
            Set<Character> cset = new HashSet<>();
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    if (!rset.add(board[r][c]))
                        return false;
                }
                if (board[c][r] != '.') {
                    if (!cset.add(board[c][r]))
                        return false;
                }
            }
        }
        Map<String, Set<Character>> map = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                var key = "r" + r / 3 + "c" + c / 3;
                if (board[r][c] == '.')
                    continue;

                if (!map.computeIfAbsent(key, k -> new HashSet<>()).add(board[r][c]))
                    return false;
            }
        }

        return true;
    }
}
