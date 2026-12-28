package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MoveParserTest {

    @Test
    void parsesColumnLetterAndRowNumber() {
        assertEquals(new Position(2, 3), new MoveParser().parse("d3"));
    }

    @Test
    void rejectsEmptyInput() {
        assertThrows(IllegalArgumentException.class, () -> new MoveParser().parse(""));
    }

    @Test
    void rejectsColumnOutsideAToH() {
        assertThrows(IllegalArgumentException.class, () -> new MoveParser().parse("i3"));
    }

    @Test
    void rejectsRowOutsideOneToEight() {
        assertThrows(IllegalArgumentException.class, () -> new MoveParser().parse("a9"));
    }
}
