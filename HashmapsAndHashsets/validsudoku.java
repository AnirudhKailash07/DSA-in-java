class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<String> seen = new HashSet<>();
        for(int i = 0; i < 9; i++) {
            for(int j = 0; j < 9; j++) {
                char num = board[i][j];
                if(num == '.') {
                    continue;
                }
                String rowtag = num + "r" + i;
                String coltag = num + "c" + j;
                String boxtag = num + "b" + i / 3 + "-" + j/3;

                if(seen.contains(rowtag) || seen.contains(coltag) || seen.contains(boxtag)) {
                    return false;
                }
                seen.add(rowtag);
                seen.add(coltag);
                seen.add(boxtag);

            }

        }
        return true;
    }
}
