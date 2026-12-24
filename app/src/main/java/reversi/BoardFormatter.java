package reversi;

import java.util.Optional;

public class BoardFormatter {
    public String format(Board board) {
        StringBuilder text = new StringBuilder();
        text.append("  abcdefgh\n");
        for (int row = 0; row < Board.SIZE; row++) {
            text.append(row + 1).append(' ');
            for (int col = 0; col < Board.SIZE; col++) {
                text.append(symbol(board.colorAt(new Position(row, col))));
            }
            text.append("\n");
        }
        return text.toString();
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