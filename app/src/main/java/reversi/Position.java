package reversi;

public record Position(int row, int col) {
        public Position translate(int rowDelta, int colDelta) {
        return new Position(row + rowDelta, col + colDelta);
    }
}