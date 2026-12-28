package reversi;

public class MoveParser {
    private static final String FORMAT_HELP = "Please type a column a-h and a row 1-8, e.g. d3";

    public Position parse(String text) {
        if (text.length() != 2 || !isIndex(text.charAt(0) - 'a') || !isIndex(text.charAt(1) - '1')) {
            throw new IllegalArgumentException(FORMAT_HELP);
        }
        return new Position(text.charAt(1) - '1', text.charAt(0) - 'a');
    }

    private boolean isIndex(int value) {
        return value >= 0 && value < Board.SIZE;
    }
}