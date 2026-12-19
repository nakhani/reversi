package reversi;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    private final Board board = new Board();

    @Test
    void startingBoardHasWhiteDiscAtTopLeftOfCenter() {

        assertEquals(Optional.of(Color.WHITE), board.colorAt(new Position(3, 3)));
    }

    @Test
    void startingBoardHasBlackDiscAtTopRightOfCenter() {

        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(3, 4)));
    }

    @Test
    void startingBoardHasEmptyCorner() {

        assertEquals(Optional.empty(), board.colorAt(new Position(0, 0)));
    }

    @Test
    void cornerIsOnBoard() {
        assertTrue(board.contains(new Position(0, 0)));
    }

    @Test
    void negativeRowIsOffBoard() {
        assertFalse(board.contains(new Position(-1, 0)));
    }

    @Test
    void oppositeCornerIsOnBoard() {
        assertTrue(board.contains(new Position(7, 7)));
    }

    @Test
    void columnEightIsOffBoard() {
        assertFalse(board.contains(new Position(0, 8)));
    }
}