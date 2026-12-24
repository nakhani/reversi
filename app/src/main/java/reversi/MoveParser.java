package reversi;

public class MoveParser {
    public Position parse(String text) {
        int col = text.charAt(0) - 'a';
        int row = text.charAt(1) - '1';
        return new Position(row, col);
    }
}