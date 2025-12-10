import java.util.Scanner;
import java.util.Random;

class TicTacToe {
    static char[][] board;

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
    public static void displayBoard() {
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
    public static boolean isRowWin() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == board[i][1] && board[i][0] != ' ' && board[i][1] == board[i][2]) {
                return true;
            }
        }
        return false;
    }

    // col win
    public static boolean isColWin() {
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == board[1][i] && board[0][i] != ' ' && board[1][i] == board[2][i]) {
                return true;
            }
        }
        return false;
    }

    // diagnal win
    public static boolean isDiagWin() {

        if (board[0][0] == board[1][1] && board[0][0] != ' ' && board[1][1] == board[2][2]
                || board[0][2] == board[1][1] && board[0][2] != ' ' && board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    // only work is to mark the place
    public static void markPlace(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static boolean isFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ')
                    return false;
            }
        }
        return true;
    }
}

abstract class Player {
    String name;
    char symbol;

    abstract void makeMove();

    boolean isValidMove(int row, int col) {
        if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {

            if (TicTacToe.board[row][col] == ' ') {
                return true;
            }
        }
        return false;
    }
}

class HumanPlayer extends Player {
    HumanPlayer() {

    }

    HumanPlayer(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    void makeMove() {
        Scanner scan = new Scanner(System.in);
        int row, col;

        do {
            System.out.println("Enter Row and Col No : ");
            row = scan.nextInt();
            col = scan.nextInt();
        } while (!isValidMove(row, col));

        TicTacToe.markPlace(row, col, symbol);
    }

    // common method for human as well as computer
    // boolean isValidMove(int row, int col) {
    // if (row >= 0 && row <= 2 && col >= 0 && col <= 2) {

    // if (TicTacToe.board[row][col] == ' ') {
    // return true;
    // }
    // }
    // return false;
    // }
}

class ComputerPlayer extends Player {

    ComputerPlayer(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    void makeMove() {
        int row, col;
        do {
            Random r1 = new Random();
            row = r1.nextInt(3);
            col = r1.nextInt(3);
        } while (!isValidMove(row, col));

        TicTacToe.markPlace(row, col, symbol);
    }
}

class BoardGame {
    public static void main(String[] args) {
        TicTacToe t1 = new TicTacToe();
        HumanPlayer h1 = new HumanPlayer();
        // HumanPlayer h2 = new HumanPlayer();
        ComputerPlayer c1 = new ComputerPlayer("Jarvis", 'O');
        // HumanPlayer common;
        Player p;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your player1 name");
        System.out.println("Enter your player1 symbol");
        String name1 = scan.next();
        char symbol1 = scan.next().charAt(0);
        h1.name = name1;
        h1.symbol = symbol1;

        // since here player2 is not available..
        // System.out.println("Enter your player2 name");
        // System.out.println("Enter your player2 symbol");
        // String name2 = scan.next();
        // char symbol2 = scan.next().charAt(0);
        // h2.name = name2;
        // h2.symbol = symbol2;

        // we have to accept both class objects but here common only accepts HumanPlayer
        // object
        // common = h1;

        // we use common class for human and computer class such as inheritance now
        // parent can hold both class object
        p = h1;

        while (true) {
            // check before moves where board is full or not
            if (TicTacToe.isFull()) {
                System.out.println("Match Draw");
                break;
            }

            System.out.println(p.name + " Move Now");
            p.makeMove();
            TicTacToe.displayBoard();

            if (TicTacToe.isColWin() || TicTacToe.isRowWin() || TicTacToe.isDiagWin()) {
                System.out.println(p.name + " Won");
                break;
            } else {
                if (p == h1) {
                    p = c1;
                } else {
                    p = h1;
                }
            }
        }

        // t1.board[0][0] = 'X';
        // t1.board[0][1] = 'X';
        // t1.board[0][2] = 'X';
        // t1.markPlace(0, 0, 'X');
        // t1.markPlace(0, 1, 'O');
        // t1.markPlace(1, 1, 'X');
        // t1.markPlace(0, 2, 'O');
        // t1.markPlace(2, 2, 'X');
        // t1.displayBoard();
    }
}
