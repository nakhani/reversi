package reversi;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Board {
    private final Map<Position, Color> discs = new HashMap<>();

    public Board() {
        discs.put(new Position(3, 3), Color.WHITE);
        discs.put(new Position(3, 4), Color.BLACK);
        discs.put(new Position(4, 3), Color.BLACK);
        discs.put(new Position(4, 4), Color.WHITE);
    }

    public Optional<Color> colorAt(Position position) {
        return Optional.ofNullable(discs.get(position));
    }
}