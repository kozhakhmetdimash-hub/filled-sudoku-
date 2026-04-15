public class MyProgram
{
    public static int[][] board = new int[9][9];
    public static void main(String[] args)
    {
        for (int i=0;i<board.length;i++){
            for (int j=0;j<board[0].length;j++){
                board[i][j]=0;
            }
        }
        fillBoard(0,0);
        printBoard();
        System.out.println(testRowsAreValid());
        System.out.println(testColumnsAreValid());
        System.out.println(testBoxesAreValid());
    }
    public static boolean fillBoard(int row, int col) {
        if (row == 9) return true;
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col + 1) % 9;
        boolean[] used = new boolean[10]; 
        for (int i = 0; i < 9; i++) {
            int num = randomSingleNumberGenerator();
            if (used[num]) continue;
                used[num] = true;
            if (valid(row, col, num)) {
                board[row][col] = num;
                if (fillBoard(nextRow, nextCol)) {
                    return true;
                }
            }
        }
        board[row][col] = 0; 
        return false;
    }
    
    public static int randomSingleNumberGenerator(){
        return (int)(Math.random()*9)+1;
    }
    public static boolean valid(int r, int c, int n){
        for (int i=0;i<board.length;i++){
            if (board[r][i]==n){
                return false;
            }
        }
        for (int i=0;i<board.length;i++){
            if (board[i][c]==n){
                return false;
            }
        }
        int boxRow = (r / 3) * 3;
        int boxCol = (c / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[boxRow + i][boxCol + j] == n) {
                return false;
                }
            }
        }
        return true;
    }
    public static boolean testRowsAreValid() {
        for (int i = 0; i < 9; i++) {
            boolean[] seen = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int num = MyProgram.board[i][j];
                if (seen[num]) {
                    return false;
                }
                seen[num] = true;
            }
        }
        return true;
    }
    public static boolean testColumnsAreValid() {
        for (int j = 0; j < 9; j++) {
            boolean[] seen = new boolean[10];
            for (int i = 0; i < 9; i++) {
                int num = MyProgram.board[i][j];
                if (seen[num]) {
                    return false;
                }
                seen[num] = true;
            }
        }
        return true;
    }
    public static boolean testBoxesAreValid() {
        for (int boxRow = 0; boxRow < 9; boxRow += 3) {
            for (int boxCol = 0; boxCol < 9; boxCol += 3) {
                boolean[] seen = new boolean[10];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int num = MyProgram.board[boxRow + i][boxCol + j];
                        if (seen[num]) {
                            return false;
                        }
                        seen[num] = true;
                    }
                }
            }
        }
        return true;
    }
    public static void printBoard(){
        for (int i=0;i<board.length;i++){
            for (int j=0;j<board[0].length;j++){
                System.out.print("["+board[i][j]+"] ");
            }
            System.out.println();
        }
    }
}