package reversi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.IntStream;
import java.util.Arrays;

public class Board {
    public static final int SIZE = 8;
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
        Position current = move.translate(direction);

        while (colorAt(current).equals(Optional.of(color.opponent()))) {
            found.add(current);
            current = current.translate(direction);
        }

        if (colorAt(current).equals(Optional.of(color))) {
            return found;
        }
        return List.of();
    }

    public List<Position> discsToFlip(Position move, Color color) {
        return Arrays.stream(Direction.values())
                .flatMap(direction -> discsToFlip(move, color, direction).stream())
                .toList();
    }

    public boolean isLegalMove(Position move, Color color) {
        if (!contains(move) || colorAt(move).isPresent()) {
            return false;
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

    public List<Position> legalMoves(Color color) {
        return IntStream.range(0, SIZE).boxed()
                .flatMap(row -> IntStream.range(0, SIZE).mapToObj(col -> new Position(row, col)))
                .filter(position -> isLegalMove(position, color))
                .toList();
    }

    public long emptyCount() {
        return SIZE * SIZE - discs.size();
    }
}