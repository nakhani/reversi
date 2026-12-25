package reversi;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BoardFormatter {
    public String format(Board board) {

        return "  a b c d e f g h\n" + IntStream.range(0, Board.SIZE)
                .mapToObj(row -> formatRow(board, row))
                .collect(Collectors.joining());
    }

    private String formatRow(Board board, int row) {
        return (row + 1) + " " + IntStream.range(0, Board.SIZE)
                .mapToObj(col -> symbol(board.colorAt(new Position(row, col))))
                .collect(Collectors.joining(" ")) + "\n";
    }

    private String symbol(Optional<Color> color) {
        if (color.isEmpty()) {
            return ".";
        }
        if (color.get() == Color.BLACK) {
            return "B";
        }
        return "W";
    }
}