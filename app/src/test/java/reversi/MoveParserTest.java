package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MoveParserTest {
    private final MoveParser parser = new MoveParser();

    @Test
    void parsesColumnLetterAndRowNumber() {
        assertEquals(new Position(2, 3), parser.parse("d3"));
    }

    @Test
    void rejectsEmptyInput() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse(""));
    }

    @Test
    void rejectsColumnOutsideAToH() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse("i3"));
    }

    @Test
    void rejectsRowOutsideOneToEight() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse("a9"));
    }
}
