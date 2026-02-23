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
        int rand = random.nextInt(7) + 1;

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

            for (int row = board.length-1; row >= 0 ; row--) {

                while (row >= 0  && board[row][col] == Chips.RED) {
                    human++;
                    row--;
                }

                if (human >= 4) {
                    win = true;
                    break;
                } else human = 0;
            }

        }
        return win;
    }


    public boolean horizontalWin() {
        int human = 0;
        boolean winSearch = false;
        for (int row = board.length - 1; row >= 0; row--) {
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
        }
        return winSearch;
    }


    public boolean diagonalLeftWin() {

        return diagonalWinRow0() || diagonalWinRow1() || diagonalWinRow2()
               || diagonalWinRow3() || diagonalWinRow4() || diagonalWinRow5();
    }

    public boolean diagonalRightWin() {

        return diagonalWinRight0() || diagonalWinRight1() || diagonalWinRight2()
                || diagonalWinRight3() || diagonalWinRight4() || diagonalWinRight5();
    }

    public boolean diagonalWinRow0() {
        int human = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 3;
                while (col <= 3 && row >= 0) {
                    human++;
                    if (board[row][col] == Chips.RED) {

                        if (human >= 4) {
                            winSearch = true;
                            break;
                        }
                    } else human=0;
                    col++;
                    row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRow1() {
        int human = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 4;
                while (col <= 4 && row >= 0) {
                    human++;
                    if (board[row][col] == Chips.RED) {

                        if (human >= 4) {
                            winSearch = true;
                            break;
                        }
                    } else human = 0;
                    col++;
                    row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRow2() {
        int human = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 5;


        while (col <= 5 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {

                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col++;
            row--;
        }
        return winSearch;
    }


    public boolean diagonalWinRow3() {
        int human = 0;
        boolean winSearch = false;
        int col = 1;
        int row = 5;


        while (col <= 6 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col++;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinRow4() {
        int human = 0;
        boolean winSearch = false;
        int col = 2;
        int row = 5;
        while (col <= 6 && row >= 1) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col++;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRow5() {
        int human = 0;
        boolean winSearch = false;
        int col = 3;
        int row = 5;
        while (col <= 6 && row >= 2) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col++;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinRight0() {
        int human = 0;
        boolean winSearch = false;
        int col = 3;
        int row = 5;
        while (col >= 0 && row >= 2) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinRight1() {
        int human = 0;
        boolean winSearch = false;
        int col = 4;
        int row = 5;
        while (col >= 0 && row >= 2) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRight2() {
        int human = 0;
        boolean winSearch = false;
        int col = 5;
        int row = 5;
        while (col >= 0 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRight3() {
        int human = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 5;
        while (col >= 0 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }


    public boolean diagonalWinRight4() {
        int human = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 4;
        while (col >= 0 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRight5() {
        int human = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 3;
        while (col >= 0 && row >= 0) {
            human++;
            if (board[row][col] == Chips.RED) {
                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col--;
            row--;
        }
        return winSearch;
    }



    //cpu wins

    public boolean verticalWinCPU() {


        int cpu = 0;
        boolean win = false;
        for (int col = 0; col < 7; col++) {

            int row = 5;
            boolean sreachWin = false;

            while (row >= 0) {
                while (board[row][col] == Chips.YELLOW) { // I think this is happening because if red chips at the top of the array are being read, it goes past -1
                    row--;
                    cpu++;
                    if (row == -1) {
                        break;
                    }
                    if (cpu >= 4) sreachWin = true;
                }
                row--;
            }
            if (sreachWin) {
                System.out.println("CPU Wins V!");
                win = true;
                break;
            } else {
                cpu = 0;
            }
        }

        return win;
    }


    public boolean horizontalWinCPU() {
        int cpu = 0;
        boolean winSearch = false;

        for (int row = board.length - 1; row >= 0; row--) {

            for (int col = 0; col < board[row].length; col++) {

                while (col != 7 && board[row][col] == Chips.YELLOW) {
                    cpu++;
                    col++;

                }
                if (cpu >= 4) {
                    winSearch = true;
                } else {
                    cpu = 0;
                }

            }
        }

        return winSearch;
    }


    public boolean diagonalLeftWinCPU() {

        return diagonalWinCPU1() || diagonalWinCPU2() || diagonalWinCPU3()
                || diagonalWinCPU4() || diagonalWinCPU5() || diagonalWinCPU6();
    }

    public boolean diagonalRightWinCPU() {

        return diagonalWinRightCPU1() || diagonalWinRightCPU2() || diagonalWinRightCPU3()
                || diagonalWinRightCPU4() || diagonalWinRightCPU5() || diagonalWinRightCPU6();
    }

    public boolean diagonalWinCPU1() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 3;
        while (col <= 3 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {

                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu =0;
            col++;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinCPU2() {
        int human = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 4;
        while (col <= 4 && row >= 0) {
            human++;
            if (board[row][col] == Chips.YELLOW) {

                if (human >= 4) {
                    winSearch = true;
                    break;
                }
            } else human = 0;
            col++;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinCPU3() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 0;
        int row = 5;


        while (col <= 5 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {

                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col++;
            row--;
        }
        return winSearch;
    }


    public boolean diagonalWinCPU4() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 1;
        int row = 5;


        while (col <= 6 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col++;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinCPU5() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 2;
        int row = 5;
        while (col <= 6 && row >= 1) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col++;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinCPU6() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 3;
        int row = 5;
        while (col <= 6 && row >= 2) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col++;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinRightCPU1() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 3;
        int row = 5;
        while (col >= 0 && row >= 2) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }
    public boolean diagonalWinRightCPU2() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 4;
        int row = 5;
        while (col >= 0 && row >= 2) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRightCPU3() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 5;
        int row = 5;
        while (col >= 0 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRightCPU4() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 5;
        while (col >= 0 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }


    public boolean diagonalWinRightCPU5() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 4;
        while (col >= 0 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }

    public boolean diagonalWinRightCPU6() {
        int cpu = 0;
        boolean winSearch = false;
        int col = 6;
        int row = 3;
        while (col >= 0 && row >= 0) {
            cpu++;
            if (board[row][col] == Chips.YELLOW) {
                if (cpu >= 4) {
                    winSearch = true;
                    break;
                }
            } else cpu = 0;
            col--;
            row--;
        }
        return winSearch;
    }

}