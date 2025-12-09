
class TicTacToe {
    char[][] board;

    TicTacToe() {
        board = new char[3][3];
        initBoard();
    }

    // initialize board
    public void initBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[1].length; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // for displaying board
    public void displayBoard() {
        System.out.println("-------------------");
        for (int i = 0; i < board.length; i++) {
            System.out.print("|  ");

            for (int j = 0; j < board[1].length; j++) {
                System.out.print(board[i][j] + "  " + "|  ");
            }
            System.out.println();
            System.out.println("-------------------");
        }
    }

    // row win
    public boolean rowWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                System.out.println("Row Win");
                return true;
            }
        }
        return false;
    }

    // col win
    public boolean colWin() {
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                System.out.println("Col Win");
                return true;
            }
        }
        return false;
    }

    // diagnal win
    public boolean diagWin() {

        if (board[0][0] == board[1][1] && board[1][1] == board[2][2]

                || board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            System.out.println("Diagnol Win");
            return true;
        }

        return false;
    }

    public void markPlace(int x, int y, char player) {

        if (player != 'X' && player != 'O') {
            System.out.println("Invalid Input");
            return;
        }

        if (x < 0 || x > 2 || y < 0 || y > 2) {
            System.out.println("Invalid Co-Ordinates");
            return;
        }

        if (board[x][y] == ' ')
            board[x][y] = player;
        else
            System.out.println("Place Already Occupied");

        // colWin();
        // rowWin();
        // diagWin();

    }
}

class BoardGame {
    public static void main(String[] args) {
        System.out.println("Hellow World");
        TicTacToe t1 = new TicTacToe();
        // t1.board[0][0] = 'X';
        // t1.board[0][1] = 'X';
        // t1.board[0][2] = 'X';
        t1.markPlace(0, 0, 'X');
        t1.markPlace(0, 1, 'O');
        t1.markPlace(1, 1, 'X');
        t1.markPlace(0, 2, 'O');
        t1.markPlace(2, 2, 'X');
        t1.displayBoard();
    }
}
