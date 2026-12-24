package reversi;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BoardFormatter {
    public String format(Board board) {
        StringBuilder text = new StringBuilder();
        text.append("  abcdefgh\n");
        for (int row = 0; row < Board.SIZE; row++) {
            text.append(formatRow(board, row));
        }
        return text.toString();
    }

    private String formatRow(Board board, int row) {
        return (row + 1) + " " + IntStream.range(0, Board.SIZE)
                .mapToObj(col -> symbol(board.colorAt(new Position(row, col))))
                .collect(Collectors.joining()) + "\n";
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