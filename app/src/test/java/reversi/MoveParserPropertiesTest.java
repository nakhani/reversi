package reversi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.CharRange;
import net.jqwik.api.constraints.IntRange;

class MoveParserPropertiesTest {

    private final MoveParser parser = new MoveParser();

    @Property
    void everySquareNameIsParsedToItsPosition(@ForAll @CharRange(from = 'a', to = 'h') char column,
                                              @ForAll @IntRange(min = 1, max = 8) int row) {
        String text = "" + column + row;

        assertEquals(new Position(row - 1, column - 'a'), parser.parse(text));
    }
}