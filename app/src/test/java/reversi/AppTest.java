package reversi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test void greetsPersonByName() {
        assertEquals("Hello Najmeh!", App.greet("Najmeh"));
    }

    @Test void greetsStrangerWhenNameIsEmpty() {
        assertEquals("Hello stranger!", App.greet(""));
    }
}