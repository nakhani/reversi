package reversi;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Board board = new Board();
        Game game = new Game(board);
        BoardFormatter formatter = new BoardFormatter();
        MoveParser parser = new MoveParser();
        try (Scanner scanner = new Scanner(System.in)) {

            while (!game.isOver()) {
                System.out.print(formatter.format(board, game.currentPlayer()));
                System.out.print(game.currentPlayer() + " to move: ");
                String input = scanner.nextLine();
                try {
                    game.play(parser.parse(input));
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid move, try again.");
                }
            }
            System.out.print(formatter.format(board, game.currentPlayer()));
            System.out.println("Black: " + board.countOf(Color.BLACK) + ", White: " + board.countOf(Color.WHITE));
            System.out.println(game.winner().map(color -> color + " wins!").orElse("Draw!"));
        }
    }
}