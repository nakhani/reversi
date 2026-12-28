package reversi;

public class MoveParser {
    private static final String FORMAT_HELP = "Please type a column a-h and a row 1-8, e.g. d3";
    public Position parse(String text) {
        if (text.length() != 2) {
            throw new IllegalArgumentException(FORMAT_HELP);
        }
        int col = text.charAt(0) - 'a';
        if (col < 0 || col >= Board.SIZE) {
            throw new IllegalArgumentException(FORMAT_HELP);
        }
        int row = text.charAt(1) - '1';
        if (row < 0 || row >= Board.SIZE) {
            throw new IllegalArgumentException(FORMAT_HELP);
        }
        return new Position(row, col);
    }
}