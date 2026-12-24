package reversi;

public class MoveParser {
    public Position parse(String text) {
        if (text.length() != 2) {
            throw new IllegalArgumentException("Invalid move");
        }
        int col = text.charAt(0) - 'a';
        int row = text.charAt(1) - '1';
        return new Position(row, col);
    }
}