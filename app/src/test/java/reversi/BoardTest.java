package reversi;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test void startingBoardHasWhiteDiscAtTopLeftOfCenter() {
        Board board = new Board();
        assertEquals(Optional.of(Color.WHITE), board.colorAt(new Position(3, 3)));
    }
    @Test void startingBoardHasBlackDiscAtTopRightOfCenter() {
        Board board = new Board();
        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(3, 4)));
    }
    @Test void startingBoardHasEmptyCorner() {
        Board board = new Board();
        assertEquals(Optional.empty(), board.colorAt(new Position(0, 0)));
    }
}