package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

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