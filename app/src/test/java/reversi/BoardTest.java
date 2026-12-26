package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;

class BoardTest {
    private final Board board = new Board(); // Arrange: Create a new instance of the Board class for testing

    @Test
    void startingBoardHasWhiteDiscAtTopLeftOfCenter() {
        assertEquals(Optional.of(Color.WHITE), board.colorAt(new Position(3, 3)));
    }

    @Test
    void startingBoardHasBlackDiscAtTopRightOfCenter() {
        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(3, 4)));
    }

    @Test
    void startingBoardHasBlackDiscAtBottomLeftOfCenter() {
        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(4, 3)));
    }

    @Test
    void startingBoardHasWhiteDiscAtBottomRightOfCenter() {
        assertEquals(Optional.of(Color.WHITE), board.colorAt(new Position(4, 4)));
    }

    @Test
    void startingBoardHasEmptyCorner() {
        assertEquals(Optional.empty(), board.colorAt(new Position(0, 0)));
    }

    @Test
    void topLeftCornerIsOnBoard() {
        assertTrue(board.contains(new Position(0, 0)));
    }

    @Test
    void topRightCornerIsOnBoard() {
        assertTrue(board.contains(new Position(0, 7)));
    }

    @Test
    void bottomLeftCornerIsOnBoard() {
        assertTrue(board.contains(new Position(7, 0)));
    }

    @Test
    void oppositeCornerIsOnBoard() {
        assertTrue(board.contains(new Position(7, 7)));
    }

    @Test
    void negativeRowIsOffBoard() {
        assertFalse(board.contains(new Position(-1, 0)));
    }

    @Test
    void negativeColumnIsOffBoard() {
        assertFalse(board.contains(new Position(0, -1)));
    }

    @Test
    void rowEightIsOffBoard() {
        assertFalse(board.contains(new Position(8, 0)));
    }

    @Test
    void columnEightIsOffBoard() {
        assertFalse(board.contains(new Position(0, 8)));
    }

    @Test
    void placedDiscAppearsOnBoard() {
        board.place(new Position(2, 3), Color.BLACK); // Act: Place a black disc at position (2, 3)

        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(2, 3))); // Assert: Verify that the disc is
                                                                                   // now present at that position
    }

    @Test
    void placingBelowWhiteDiscFlipsItDownward() {
        List<Position> flipped = board.discsToFlip(new Position(2, 3), Color.BLACK, Direction.DOWN);

        assertEquals(List.of(new Position(3, 3)), flipped);
    }

    @Test
    void noDiscsFlipWhenLineEndsWithEmptySquare() {
        List<Position> flipped = board.discsToFlip(new Position(5, 5), Color.BLACK, Direction.UP_LEFT);

        assertEquals(List.of(), flipped);
    }

    @Test
    void noDiscsFlipWhenLineReachesEdge() {
        board.place(new Position(0, 0), Color.WHITE);

        List<Position> flipped = board.discsToFlip(new Position(0, 1), Color.BLACK, Direction.LEFT);

        assertEquals(List.of(), flipped);
    }

    @Test
    void moveFlipsDiscsInSeveralDirections() {
        board.place(new Position(4, 5), Color.WHITE);
        board.place(new Position(3, 6), Color.BLACK);

        List<Position> flipped = board.discsToFlip(new Position(5, 4), Color.BLACK);

        assertEquals(Set.of(new Position(4, 4), new Position(4, 5)), Set.copyOf(flipped));
    }

    @Test
    void moveThatFlipsDiscsIsLegal() {
        assertTrue(board.isLegalMove(new Position(2, 3), Color.BLACK));
    }

    @Test
    void moveThatFlipsNothingIsIllegal() {
        assertFalse(board.isLegalMove(new Position(0, 0), Color.BLACK));
    }

    @Test
    void moveOnOccupiedSquareIsIllegal() {
        board.place(new Position(2, 2), Color.BLACK);

        assertFalse(board.isLegalMove(new Position(4, 4), Color.BLACK));
    }

    @Test
    void moveOutsideBoardIsIllegal() {
        board.place(new Position(0, 3), Color.WHITE);
        board.place(new Position(1, 3), Color.BLACK);

        assertFalse(board.isLegalMove(new Position(-1, 3), Color.BLACK));
    }

    @Test
    void playPutsDiscOnChosenSquare() {
        board.play(new Position(2, 3), Color.BLACK);

        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(2, 3)));
    }

    @Test
    void playFlipsSandwichedDiscs() {
        board.play(new Position(2, 3), Color.BLACK);

        assertEquals(Optional.of(Color.BLACK), board.colorAt(new Position(3, 3)));
    }

    @Test
    void startingBoardHasTwoBlackDiscs() {
        assertEquals(2, board.countOf(Color.BLACK));
    }

    @Test
    void playingAMoveChangesDiscCounts() {
        board.play(new Position(2, 3), Color.BLACK);

        assertEquals(4, board.countOf(Color.BLACK));
        assertEquals(1, board.countOf(Color.WHITE));
    }

    @Test
    void blackHasFourLegalMovesAtStart() {
        assertEquals(
                Set.of(new Position(2, 3), new Position(3, 2), new Position(4, 5), new Position(5, 4)),
                Set.copyOf(board.legalMoves(Color.BLACK)));
    }

    @Test
    void startingBoardHasSixtyEmptySquares() {
        assertEquals(60, board.emptyCount());
    }
}