class Solution {
    public boolean isValidSudoku(char[][] board) {
        // row

        for (int r = 0; r < 9; r++) {
            Set<Character> set = new HashSet<>();
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.')
                    continue;
                if (!set.add(board[r][c]))
                    return false;
            }
        }

        // col

        for (int c = 0; c < 9; c++) {
            Set<Character> set = new HashSet<>();
            for (int r = 0; r < 9; r++) {
                if (board[r][c] == '.')
                    continue;
                if (!set.add(board[r][c]))
                    return false;
            }
        }

        // grid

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
