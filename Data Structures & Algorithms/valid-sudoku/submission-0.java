class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> row_digits = new HashSet<>();
        Set<Character> column_digits = new HashSet<>();
        Map<Integer, Set<Character>> squareDigits = new HashMap<>();
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[i][j] == '.'){
                    continue;
                }
                int squareIndex = (i/3) * 3 + (j/3);
                if(row_digits.contains(board[i][j])){
                    return false;
                }
                if(squareDigits.containsKey(squareIndex) && squareDigits.get(squareIndex).contains(board[i][j])){
                    return false;
                }
                if(squareDigits.containsKey(squareIndex)) {
                    squareDigits.get(squareIndex).add(board[i][j]);
                } else {
                    squareDigits.put(squareIndex, new HashSet<>(Set.of(board[i][j])));
                }
                row_digits.add(board[i][j]);
            }
            row_digits.clear();
        }
        for(int i=0; i<9; i++){
            for(int j=0; j<9; j++){
                if(board[j][i] == '.'){
                    continue;
                }
                if(column_digits.contains(board[j][i])){
                    return false;
                }
                column_digits.add(board[j][i]);
            }
            column_digits.clear();
        }
        return true;
    }
}
