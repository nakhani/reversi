package reversi;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Board board = new Board();
        Game game = new Game(board);
        BoardFormatter formatter = new BoardFormatter();
        MoveParser parser = new MoveParser();
        Scanner scanner = new Scanner(System.in);

        while (!game.isOver()) {
            System.out.print(formatter.format(board));
            System.out.print(game.currentPlayer() + " to move: ");
            String input = scanner.nextLine();
            try {
                game.play(parser.parse(input));
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid move, try again.");
            }
        }
    }
}