package reversi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Board {
    private static final int SIZE = 8;
    private final Map<Position, Color> discs = new HashMap<>();

    public Board() {
        place(new Position(3, 3), Color.WHITE);
        place(new Position(3, 4), Color.BLACK);
        place(new Position(4, 3), Color.BLACK);
        place(new Position(4, 4), Color.WHITE);
    }

    public Optional<Color> colorAt(Position position) {
        return Optional.ofNullable(discs.get(position));
    }

    public void place(Position position, Color color) {
        discs.put(position, color);
    }

    public boolean contains(Position position) {
        return position.row() >= 0 && position.row() < SIZE
                && position.col() >= 0 && position.col() < SIZE;
    }

    public List<Position> discsToFlip(Position move, Color color, Direction direction) {
        List<Position> found = new ArrayList<>();
        Position current = move.translate(direction.rowDelta(), direction.colDelta());

        while (colorAt(current).equals(Optional.of(color.opponent()))) {
            found.add(current);
            current = current.translate(direction.rowDelta(), direction.colDelta());
        }

        if (colorAt(current).equals(Optional.of(color))) {
            return found;
        }
        return List.of();
    }

    public List<Position> discsToFlip(Position move, Color color) {
        return Arrays.stream(Direction.values()) // 8 directions (boxes)
                .flatMap(direction -> discsToFlip(move, color, direction).stream()) // extract all positions to flip in
                                                                                    // each direction and flatten them
                                                                                    // into a single stream
                .toList(); // one list (basket)
    }

    public boolean isLegalMove(Position move, Color color) {
        if (!contains(move) || colorAt(move).isPresent()) {
            return false; // The square is either off the board or already occupied
        }
        List<Position> flipped = discsToFlip(move, color);
        return !flipped.isEmpty();
    }

    public void play(Position move, Color color) {
        List<Position> flipped = discsToFlip(move, color);
        place(move, color);
        for (Position position : flipped) {
            place(position, color);
        }
    }

    public long countOf(Color color) {
        return discs.values().stream()
                .filter(c -> c == color)
                .count();
    }
}