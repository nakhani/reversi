package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class GameTest {
    private final Game game = new Game();

    private Game gameWhereAllDiscsAre(Color color) {
        Board board = new Board();
        board.place(new Position(3, 3), color);
        board.place(new Position(3, 4), color);
        board.place(new Position(4, 3), color);
        board.place(new Position(4, 4), color);
        return new Game(board);
    }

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
        Position corner = new Position(0, 0);
        assertThrows(IllegalArgumentException.class, () -> game.play(corner));
    }

    @Test
    void moveIsAppliedToBoard() {
        game.play(new Position(2, 3));
        game.play(new Position(2, 2));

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
        assertTrue(gameWhereAllDiscsAre(Color.BLACK).isOver());
    }

    @Test
    void playerWithMoreDiscsWins() {
        assertEquals(Optional.of(Color.BLACK), gameWhereAllDiscsAre(Color.BLACK).winner());
    }

    @Test
    void whiteWinsWithMoreDiscs() {
        assertEquals(Optional.of(Color.WHITE), gameWhereAllDiscsAre(Color.WHITE).winner());
    }

    @Test
    void equalDiscCountIsADraw() {
        assertEquals(Optional.empty(), game.winner());
    }

    @Test
    void winnerGetsTheEmptySquares() {
        assertEquals(64, gameWhereAllDiscsAre(Color.BLACK).score(Color.BLACK));
    }

    @Test
    void drawGivesNoEmptySquares() {
        assertEquals(2, game.score(Color.BLACK));
    }
}