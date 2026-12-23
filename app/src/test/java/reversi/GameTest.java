package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class GameTest {
    private final Game game = new Game();

    @Test
    void blackMovesFirst() {
        assertEquals(Color.BLACK, game.currentPlayer());
    }
}