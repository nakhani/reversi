package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {
    @Test void positionsWithSameRowAndColumnAreEqual() {
        assertEquals(new Position(2, 3), new Position(2, 3));
    }
}