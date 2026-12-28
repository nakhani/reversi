package reversi;

public enum Color {
    BLACK("B"),
    WHITE("W");

    private final String symbol;

    Color(String symbol) {
        this.symbol = symbol;
    }

    public String symbol() {
        return symbol;
    }

    public Color opponent() {
        return this == BLACK ? WHITE : BLACK;
    }
}