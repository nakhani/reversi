package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

class ReversiAcceptanceTest {

    @Test
    void shortestGameEndsWithBlackTakingAllDiscs() {
        Game game = new Game();
        MoveParser parser = new MoveParser();

        List.of("d3", "c3", "b3", "d2", "e1", "d6", "d7", "e3", "f4")
                .forEach(move -> game.play(parser.parse(move)));

        assertTrue(game.isOver());
        assertEquals(Optional.of(Color.BLACK), game.winner());
        assertEquals(64, game.score(Color.BLACK));
        assertEquals(0, game.score(Color.WHITE));
    }

    @Test
    void illegalMoveIsRejectedAndSamePlayerTriesAgain() {
        Game game = new Game();
        MoveParser parser = new MoveParser();
        List.of("d3", "c3").forEach(move -> game.play(parser.parse(move)));

        Position a1 = parser.parse("a1");
        assertThrows(IllegalArgumentException.class, () -> game.play(a1));
        assertEquals(Color.BLACK, game.currentPlayer());

        game.play(parser.parse("b3"));
        assertEquals(Color.WHITE, game.currentPlayer());
    }

    @Test
    void playerWithNoLegalMovesPassesAndOpponentPlaysAgain() {
        Game game = new Game();
        MoveParser parser = new MoveParser();

        List.of("c4", "c3", "c2", "b2", "e6", "c1", "a1", "a3")
                .forEach(move -> game.play(parser.parse(move)));

        assertEquals(Color.WHITE, game.currentPlayer());
        assertFalse(game.isOver());
    }

    @Test
    void fullGameCanEndInADraw() {
        Game game = new Game();
        MoveParser parser = new MoveParser();

        List.of("c4", "c3", "e6", "f4", "e3", "d6", "g5", "g3", "c6", "d2",
                "c1", "d7", "c5", "f7", "e7", "f5", "c7", "b5", "a4", "b3",
                "f6", "f2", "h2", "e8", "d3", "a5", "g1", "g4", "g8", "f8",
                "a2", "e2", "a6", "h5", "c2", "b2", "d8", "b7", "b8", "b6",
                "b4", "f3", "c8", "a3", "g6", "a8", "a7", "g2", "h1", "a1",
                "d1", "h3", "b1", "h8", "h4", "g7", "e1", "f1", "h7", "h6")
                .forEach(move -> game.play(parser.parse(move)));

        assertTrue(game.isOver());
        assertEquals(Optional.empty(), game.winner());
        assertEquals(32, game.score(Color.BLACK));
        assertEquals(32, game.score(Color.WHITE));
    }
}