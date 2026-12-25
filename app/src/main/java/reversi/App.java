package reversi;

public class App {

public static void main(String[] args) {
    Board board = new Board();
    Game game = new Game(board);
    BoardFormatter formatter = new BoardFormatter();

    System.out.print(formatter.format(board));
}
}