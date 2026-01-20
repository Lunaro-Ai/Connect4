import java.util.Random;

public class Board {
    private final Chips[][] board;


    public Board() {
        board = new Chips[6][7];

        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 7; j++) {
                board[i][j] = Chips.NOCHIP;
            }
        }

        // 0r
         /*
        for (Chips[] chips:board) {
            Arrays.fill(chips, Chips.NOCHIP); //Come back and investigate. I believe this does not work
        }
        */
    }


    public void PrintBoard() {
        for (int k = 1; k < 8; k++) {
            System.out.print(k + "     ");
        }
        System.out.println();
        for (int i = 0; i < 6; i++) {

            for (int j = 0; j < 7; j++) {
                if (board[i][j] == Chips.RED) {
                    System.out.print("R     ");
                } else if (board[i][j] == Chips.YELLOW) {
                    System.out.print("Y     ");
                } else {
                    System.out.print(".     ");
                }
            }
            System.out.println("\n");
        }
    }

    public boolean validate(int number) {
        return number >= 1 && number <= 7;
    }


    public void place(int input) {
        boolean place = false;
        int row = 5;
        int col = --input;

        while (!place && row >= 0) {
            if (board[row][col] == Chips.NOCHIP) {
                board[row][col] = Chips.RED;
                place = true;
            } else {
                row--;
            }
        }
    }


    public void cpuMove() {
        Random random = new Random();
        int rand = random.nextInt(7)+1;

        boolean place = false;
        int row = 5;
        int col = --rand;

        while (!place && row >= 0) {
            if (board[row][col] == Chips.NOCHIP && board[row][col] != Chips.RED) {
                board[row][col] = Chips.YELLOW;
                place = true;
            } else {
                row--;
            }
        }

    }


    public boolean verticalWin() {


        int human = 0;
        boolean win = false;


        for (int col = 0; col < 7; col++) {

            int row = 5;
            boolean sreachWin = false;

            while (row >= 0) {
                while (board[row][col] == Chips.RED) { // I think this is happening because if red chips at the top of the array are being read, it goes past -1
                    human++;
                    row--;
                    if (row == -1) {
                        break;
                    }
                    if (human == 4) sreachWin = true;
                }
                row--;
            }
            if (sreachWin) {
                System.out.println("You win!");
                win = true;
                break;
            } else {
                human = 0;
            }
        }
        return win;
    }






        public boolean horizontalWin() {
            int human = 0;
            int cpu = 0;
            boolean winSearch = false;

            for (int row = board.length-1; row >= 0 ; row--) {

                for (int col = 0; col < board[row].length; col++) {

                    while (col != 7 && board[row][col] == Chips.RED) {
                       human++;
                       col++;

                    }
                    if (human >= 4) {
                        winSearch = true;
                    } else {
                        human = 0;
                    }
                    
                }
                if (winSearch) {
                    System.out.println("You win!");
                    break;
                }
            }
            return winSearch;
        }
    }