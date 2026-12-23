package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Set;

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
        game.play(new Position(2, 3));   // black
        game.play(new Position(2, 2));   // white: only if the previous move was actually made

        assertEquals(Color.BLACK, game.currentPlayer());
    }


}