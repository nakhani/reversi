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
        return Optional.of(Color.BLACK); 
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