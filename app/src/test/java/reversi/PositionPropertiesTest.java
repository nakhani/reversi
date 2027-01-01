package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;

class PositionPropertiesTest {

    @Property
    void translatingThereAndBackReturnsToStart(@ForAll int row, @ForAll int col,
                                               @ForAll int rowDelta, @ForAll int colDelta) {
        Position start = new Position(row, col);
        Position translated = start.translate(rowDelta, colDelta);
        Position back = translated.translate(-rowDelta, -colDelta);

        assertEquals(start, back);
    }
}