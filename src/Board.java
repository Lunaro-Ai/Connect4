import java.util.Arrays;

public class Board {
    Chips[][] board;
    int move;


    public Board() {
        board = new Chips[6][7];

        for (Chips[] chips : board) {
            Arrays.fill(chips, Chips.NOCHIP); //I DO NOT UNDERSTAND
        }

    }


    public void PrintBoard(Chips[][] board) {
        for (int k = 1; k < 8; k++) {
            System.out.print(+k + "     ");
        }
        System.out.println();
        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 7; j++) {
                if (board[i][j] == Chips.RED) {
                    System.out.print("R     ");
                } else if (board[i][j] == Chips.YELLOW) {
                    System.out.println("Y");
                } else {
                    System.out.print(".     ");
                }
            }
            System.out.println("\n");
        }
    }


    public void input(int move) {
        if (move == 1) {
            board[5][0] = Chips.RED;
        } else if (move == 2) {
            board[5][1] = Chips.RED;
        } else if (move == 3) {
            board[5][2] = Chips.RED;
        } else if (move == 4) {
            board[5][3] = Chips.RED;
        } else if (move == 5) {
            board[5][4] = Chips.RED;
        } else if (move == 6) {
            board[5][5] = Chips.RED;
        } else if (move == 7) {
            board[5][6] = Chips.RED;
        }
    }

    public void place(int col) {
        boolean place = false;
        int row = 5;
        while (!place && row < 0) {
            if (board[row][col] == Chips.NOCHIP) {
                board[row][col] = Chips.RED;
                place = true;
            } else {
                row--;

            }
        }
    }
}