package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardFormatterTest {

    @Test
    void startingBoardShowsLegalMovesForBlack() {
        String expected = """
                  a b c d e f g h
                1 . . . . . . . .
                2 . . . . . . . .
                3 . . . + . . . .
                4 . . + W B . . .
                5 . . . B W + . .
                6 . . . . + . . .
                7 . . . . . . . .
                8 . . . . . . . .
                """;

        assertEquals(expected, new BoardFormatter().format(new Board(), Color.BLACK));
    }
}