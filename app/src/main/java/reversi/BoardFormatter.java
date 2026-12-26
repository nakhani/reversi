package reversi;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class BoardFormatter {
    public String format(Board board, Color player) {

        return "  a b c d e f g h\n" + IntStream.range(0, Board.SIZE)
                .mapToObj(row -> formatRow(board, row, player))
                .collect(Collectors.joining());
    }

    private String formatRow(Board board, int row, Color player) {
        return (row + 1) + " " + IntStream.range(0, Board.SIZE)
                .mapToObj(col -> symbol(board, new Position(row, col), player))
                .collect(Collectors.joining(" ")) + "\n";
    }

    private String symbol(Board board, Position position, Color player) {
        Optional<Color> color = board.colorAt(position);
        if (color.isEmpty()) {
            if (board.isLegalMove(position, player)) {
                return "+";
            }
            return ".";
        }
        if (color.get() == Color.BLACK) {
            return "B";
        }
        return "W";
    }
}