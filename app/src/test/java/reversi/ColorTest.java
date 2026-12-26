package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ColorTest {
    @Test
    void opponentOfBlackIsWhite() {
        assertEquals(Color.WHITE, Color.BLACK.opponent());
    }

    @Test
    void opponentOfWhiteIsBlack() {
        assertEquals(Color.BLACK, Color.WHITE.opponent());
    }
}
