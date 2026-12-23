package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
}