package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MoveParserTest {

    @Test
    void parsesColumnLetterAndRowNumber() {
        assertEquals(new Position(2, 3), new MoveParser().parse("d3"));
    }

}
