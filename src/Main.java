import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        menu();
        Board board = new Board();
        board.PrintBoard(board.board);


        boolean flag = false;
        while (true) {
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                board.place(input);
            } else {
                System.out.print("Error wrong input detected\n" +
                        "Re-enter input: " );
                scanner.next();

            }
            board.PrintBoard(board.board);
        }


    }



    public static void menu() {
        System.out.println("Welcome to connect four!");
        System.out.println("Input number to place your chip: ");


    }
}
