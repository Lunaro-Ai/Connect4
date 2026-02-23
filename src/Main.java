import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        menu();
        Board board = new Board();
        board.PrintBoard();


        boolean flag = false;
        while (!flag) {
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                if (!board.validate(input)) {
                    boolean flag2 = false;
                    scanner.nextLine();
                    while (!flag2) {
                        System.out.print("Error wrong input detected\n" +
                                "Re-enter input: " );
                        input = scanner.nextInt();
                        flag2 = board.validate(input);
                    }
                }

                board.place(input);

            } else {
                System.out.print("Error wrong input detected\n" +
                        "Re-enter input: " );
                scanner.next();
            }
            board.cpuMove();
            System.out.println("CPUS turn loading...complete!");
            board.PrintBoard();
            if (board.verticalWin() || board.horizontalWin()||
                    board.diagonalLeftWin() || board.diagonalRightWin()) {
                System.out.println("Human Wins!");
                flag = true;
            }

            if (board.verticalWinCPU() || board.horizontalWinCPU() || board.diagonalRightWinCPU() || board.diagonalLeftWinCPU()) {
                System.out.println("CPU Wins!");
                flag = true;
            }
        }


    }



    public static void menu() {
        System.out.println("Welcome to connect four!");
        System.out.println("Input number to place your chip: ");


    }
}
