package reversi;

public enum Color {
    BLACK,
    WHITE;

    public Color opponent() {
        return this == BLACK ? WHITE : BLACK;
    }
}