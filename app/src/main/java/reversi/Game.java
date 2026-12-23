package reversi;

public class Game {
    private Color currentPlayer = Color.BLACK;

    public Color currentPlayer() {
        return currentPlayer;
    }
    public void play(Position move) {
        currentPlayer = currentPlayer.opponent();
    }
}