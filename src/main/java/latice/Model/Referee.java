package latice.Model;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class Referee {

    private List<Player> players = new ArrayList<Player>();
    private Player currentPlayer;
    private Board board;
    private int cycleCount;
    private static final int MAX_CYCLES = 10;

    public Referee(List<Player> players, Board board) {
        this.players = players;
        this.board = board;
        this.cycleCount = 0;
        this.currentPlayer = chooseStartingPlayer();
    }

    private Player chooseStartingPlayer() {
        Random random = new Random();
        return players.get(random.nextInt(players.size()));
    }

    public void nextTurn() {
        int index = players.indexOf(currentPlayer);
        if (index == players.size() - 1) {
            cycleCount++;
        }
        currentPlayer = players.get((index + 1) % players.size());
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Player getOtherPlayer() {
        int index = players.indexOf(currentPlayer);
        return players.get((index + 1) % players.size());
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Board getBoard() {
        return board;
    }

    public int getCycleCount() {
        return cycleCount;
    }

    public int getMaxCycles() {
        return MAX_CYCLES;
    }
}