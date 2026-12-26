package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PositionTest {
    @Test
    void positionsWithSameRowAndColumnAreEqual() {
        assertEquals(new Position(2, 3), new Position(2, 3));
    }

    @Test
    void translatingMovesToNewPosition() {
        assertEquals(new Position(2, 4), new Position(2, 3).translate(0, 1));
    }

    @Test
    void translatingInADirectionMovesOneStep() {
        assertEquals(new Position(3, 3), new Position(2, 3).translate(Direction.DOWN));
    }
}