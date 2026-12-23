package reversi;


public class Game {
    private final Board board = new Board();
    private Color currentPlayer = Color.BLACK;

    public Color currentPlayer() {
        return currentPlayer;
    }

    public void play(Position move) {
        if (!board.isLegalMove(move, currentPlayer)) {
            throw new IllegalArgumentException("Illegal move");
        }

        board.play(move, currentPlayer);

        currentPlayer = currentPlayer.opponent();
    }

}