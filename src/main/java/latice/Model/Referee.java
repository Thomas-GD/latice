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

    public boolean validatePlacement(Tile tile, Position pos) {

        System.out.println("---- VALIDATION ----");
        System.out.println("Position : " + pos.getX() + "," + pos.getY());
        System.out.println("Tuile : " + tile.getColor() + " " + tile.getShape());

        if (board.isTileAt(pos)) {
            System.out.println("❌ Case déjà occupée");
            return false;
        }

        if (board.isEmpty()) {
            if (board.getSquareType(pos) == SquareType.MOON) {
                System.out.println("✅ Premier coup sur la lune");
                return true;
            } else {
                System.out.println("❌ Premier coup doit être sur la lune");
                return false;
            }
        }

        Position[] neighbors = {
            new Position(pos.getX() + 1, pos.getY()),
            new Position(pos.getX() - 1, pos.getY()),
            new Position(pos.getX(), pos.getY() + 1),
            new Position(pos.getX(), pos.getY() - 1)
        };

        boolean hasNeighbor = false;

        for (Position neighbor : neighbors) {
            Tile neighborTile = board.getTile(neighbor);

            System.out.println("Voisin : " + neighbor.getX() + "," + neighbor.getY());

            if (neighborTile != null) {
                hasNeighbor = true;

                System.out.println("  -> Tuile trouvée : " 
                    + neighborTile.getColor() + " " 
                    + neighborTile.getShape());

                boolean sameColor = neighborTile.getColor().equals(tile.getColor());
                boolean sameShape = neighborTile.getShape().equals(tile.getShape());

                if (sameColor) System.out.println("  -> Même couleur");
                if (sameShape) System.out.println("  -> Même forme");

                if (!sameColor && !sameShape) {
                    System.out.println("❌ Aucune correspondance");
                    return false;
                }
            }
        }

        if (!hasNeighbor) {
            System.out.println("❌ Aucun voisin");
            return false;
        }

        System.out.println("✅ Placement valide");
        return true;
    }
}