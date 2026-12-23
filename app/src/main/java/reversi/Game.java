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
        currentPlayer = currentPlayer.opponent();
    }
}