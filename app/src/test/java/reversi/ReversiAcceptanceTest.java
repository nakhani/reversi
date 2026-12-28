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

        assertThrows(IllegalArgumentException.class, () -> game.play(parser.parse("a1")));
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
}