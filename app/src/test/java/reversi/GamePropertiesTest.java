package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Size;

class GamePropertiesTest {

    @Property
    void everyMoveAddsOneDiscAndFlipsAtLeastOne(
            @ForAll @Size(max = 60) List<@IntRange(min = 0, max = 100) Integer> choices) {
        Board board = new Board();
        Game game = new Game(board);

        for (int choice : choices) {
            if (game.isOver()) {
                return;
            }
            Color player = game.currentPlayer();
            List<Position> moves = board.legalMoves(player);
            long mineBefore = board.countOf(player);            
            long theirsBefore = board.countOf(player.opponent());   

            game.play(moves.get(choice % moves.size()));

            long flipped = theirsBefore - board.countOf(player.opponent());  
            assertTrue(flipped >= 1);                                      
            assertEquals(mineBefore + 1 + flipped, board.countOf(player));  
        }
    }
}