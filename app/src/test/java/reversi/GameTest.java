package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

class GameTest {
    private final Game game = new Game();

    @Test
    void blackMovesFirst() {
        assertEquals(Color.BLACK, game.currentPlayer());
    }

    @Test
    void turnPassesToWhiteAfterBlackMoves() {
        game.play(new Position(2, 3));

        assertEquals(Color.WHITE, game.currentPlayer());
    }

    @Test
    void illegalMoveIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> game.play(new Position(0, 0)));
    }

    @Test
    void moveIsAppliedToBoard() {
        game.play(new Position(2, 3)); // black
        game.play(new Position(2, 2)); // white: only if the previous move was actually made

        assertEquals(Color.BLACK, game.currentPlayer());
    }

    @Test
    void playerWithNoLegalMovesIsSkipped() {
        Board board = new Board();
        board.place(new Position(3, 3), Color.BLACK);
        board.place(new Position(4, 4), Color.BLACK);
        board.place(new Position(0, 0), Color.BLACK);
        board.place(new Position(0, 1), Color.WHITE);
        board.place(new Position(7, 0), Color.BLACK);
        board.place(new Position(7, 1), Color.WHITE);
        Game customGame = new Game(board);

        customGame.play(new Position(0, 2));

        assertEquals(Color.BLACK, customGame.currentPlayer());
    }

    @Test
    void newGameIsNotOver() {
        assertFalse(game.isOver());
    }

    @Test
    void gameIsOverWhenNoPlayerCanMove() {
        Board board = new Board();
        board.place(new Position(3, 3), Color.BLACK);
        board.place(new Position(4, 4), Color.BLACK);
        Game customGame = new Game(board);

        assertTrue(customGame.isOver());
    }

    @Test
    void playerWithMoreDiscsWins() {
        Board board = new Board();
        board.place(new Position(3, 3), Color.BLACK);
        board.place(new Position(4, 4), Color.BLACK);
        Game customGame = new Game(board);

        assertEquals(Optional.of(Color.BLACK), customGame.winner());
    }

    @Test
    void whiteWinsWithMoreDiscs() {
        Board board = new Board();
        board.place(new Position(3, 4), Color.WHITE);
        board.place(new Position(4, 3), Color.WHITE);
        Game customGame = new Game(board);

        assertEquals(Optional.of(Color.WHITE), customGame.winner());
    }

    @Test
    void equalDiscCountIsADraw() {
        assertEquals(Optional.empty(), game.winner());
    }

    @Test
    void winnerGetsTheEmptySquares() {
        Board board = new Board();
        board.place(new Position(3, 3), Color.BLACK);
        board.place(new Position(4, 4), Color.BLACK);
        Game customGame = new Game(board);

        assertEquals(64, customGame.score(Color.BLACK));
    }

    @Test
    void drawGivesNoEmptySquares() {
        assertEquals(2, game.score(Color.BLACK));
    }

}