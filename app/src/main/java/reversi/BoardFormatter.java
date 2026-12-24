package reversi;

import java.util.Optional;

public class BoardFormatter {
    public String format(Board board) {
        StringBuilder text = new StringBuilder();
        text.append("  abcdefgh\n");
        for (int row = 0; row < Board.SIZE; row++) {
            text.append(row + 1).append(' ');
            for (int col = 0; col < Board.SIZE; col++) {
                Optional<Color> color = board.colorAt(new Position(row, col));
                if (color.isEmpty()) {
                    text.append('.');
                } else if (color.get() == Color.BLACK) {
                    text.append('B');
                } else {
                    text.append('W');
                }
            }
            text.append("\n");
        }
        return text.toString();
    }
}