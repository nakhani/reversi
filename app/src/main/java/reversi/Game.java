package reversi;

import java.util.Optional;

public class Game {
    private final Board board;
    private Color currentPlayer = Color.BLACK;

    public Game() {
        this(new Board());
    }

    public Game(Board board) {
        this.board = board;
    }

    public Color currentPlayer() {
        return currentPlayer;
    }

    public boolean isOver() {
        return board.legalMoves(currentPlayer).isEmpty() && board.legalMoves(currentPlayer.opponent()).isEmpty();
    }

    public Optional<Color> winner() {
        long black = board.countOf(Color.BLACK);
        long white = board.countOf(Color.WHITE);
        if (black > white) {
            return Optional.of(Color.BLACK);
        }
        if (white > black) {
            return Optional.of(Color.WHITE);
        }
        return Optional.empty();
    }

    public void play(Position move) {
        if (!board.isLegalMove(move, currentPlayer)) {
            throw new IllegalArgumentException("Illegal move");
        }

        board.play(move, currentPlayer);

        if (!board.legalMoves(currentPlayer.opponent()).isEmpty()) {
            currentPlayer = currentPlayer.opponent();
        }
    }

}