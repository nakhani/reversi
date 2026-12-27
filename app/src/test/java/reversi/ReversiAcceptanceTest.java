package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}