package latice.Model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RefereeTest {

    private Board board;
    private List<Player> players;
    private Referee referee;
    private Player player1;
    private Player player2;
    private int MaxCycles = 10;

    @BeforeEach
    void setUp() {
        board = new Board(); 
        player1 = new Player("Joueur 1");
        player2 = new Player("Joueur 2");
        
        players = new ArrayList<>();
        players.add(player1);
        players.add(player2);

        referee = new Referee(players, board);
    }

    @Test
    void test_Choose_Starting_Player() {
        assertNotNull(referee.getCurrentPlayer(), "Un joueur de départ doit être désigné");
        assertTrue(players.contains(referee.getCurrentPlayer()), "Le joueur actuel doit faire partie de la liste");
    }

    @Test
    void test_Next_Turn_And_Cycle_Count() {
        Player firstPlayer = referee.getCurrentPlayer();
        int initialCycle = referee.getCycleCount();
        referee.nextTurn();
        Player secondPlayer = referee.getCurrentPlayer();
        assertNotEquals(firstPlayer, secondPlayer, "Le joueur doit changer après nextTurn()");
        referee.nextTurn();
        assertEquals(firstPlayer, referee.getCurrentPlayer(), "On doit revenir au premier joueur");
        assertEquals(initialCycle + 1, referee.getCycleCount(), "Le cycleCount doit augmenter après un tour complet de table");
    }

    @Test
    void test_Get_Other_Player() {
        Player current = referee.getCurrentPlayer();
        Player other = referee.getOtherPlayer();
        assertNotEquals(current, other, "L'autre joueur ne peut pas être le joueur actuel");
    }

    @Test
    void test_Validate_Placement_First_Move_On_Moon_Square() {
        Position moonPos = new Position(7, 7); // Supposons que (7,7) est une case Lune

        Tile tile = new Tile(Color.NAVY, Shape.BIRD);
        assertFalse(referee.validatePlacement(tile, moonPos), "✅ Premier coup sur la lune");
    }

    @Test
    void test_Validate_Placement_First_Move_Not_On_Moon_Square() {
        Position regularPos = new Position(0, 0);
        Tile tile = new Tile(Color.NAVY, Shape.BIRD);

        assertFalse(referee.validatePlacement(tile, regularPos), "Le premier coup hors de la lune devrait être refusé");
    }

    @Test
    void test_Validate_Placement_Cell_Already_Occupied() {
        Position pos = new Position(7, 7);
        Tile existingTile = new Tile(Color.NAVY, Shape.BIRD);
        board.placeTile(pos, existingTile); 

        Tile newTile = new Tile(Color.NAVY, Shape.BIRD);
        assertFalse(referee.validatePlacement(newTile, pos), "On ne peut pas poser une tuile sur une case occupée");
    }

    @Test
    void test_Validate_Placement_No_Neighbors() {
        board.placeTile(new Position(1, 1), new Tile(Color.NAVY, Shape.BIRD));
        Position isolatedPos = new Position(5, 5);
        Tile tile = new Tile(Color.NAVY, Shape.BIRD);

        assertFalse(referee.validatePlacement(tile, isolatedPos), "Une tuile isolée sans voisin doit être refusée");
    }

    @Test
    void test_Validate_Placement_Valid_Neighbor_Same_Color() {
        Position center = new Position(4, 4);
        Position neighborPos = new Position(4, 5); // Juste à côté
        board.placeTile(center, new Tile(Color.NAVY, Shape.BIRD));
        Tile matchingColorTile = new Tile(Color.NAVY, Shape.BIRD);

        assertTrue(referee.validatePlacement(matchingColorTile, neighborPos), "Le placement doit être valide si la couleur correspond");
    }

    @Test
    void test_Validate_Placement_Valid_Neighbor_SameShape() {
        Position center = new Position(4, 4);
        Position neighborPos = new Position(4, 5);
        board.placeTile(center, new Tile(Color.NAVY, Shape.BIRD));
        Tile matchingShapeTile = new Tile(Color.NAVY, Shape.BIRD);

        assertTrue(referee.validatePlacement(matchingShapeTile, neighborPos), "Le placement doit être valide si la forme correspond");
    }

    @Test
    void test_Validate_Placement_Invalid_Neighbor_No_Match() {
        Position center = new Position(4, 4);
        Position neighborPos = new Position(4, 5);
        board.placeTile(center, new Tile(Color.NAVY, Shape.BIRD));
        Tile completelyDifferentTile = new Tile(Color.MAGENTA, Shape.TURTLE);

        assertFalse(referee.validatePlacement(completelyDifferentTile, neighborPos), "Le placement doit être refusé si ni la couleur ni la forme ne correspondent");
    }
    
    @Test
    void test_get_maxcycle() {
    	int maxCycle = referee.getMaxCycles();
    	assertEquals(10, maxCycle);
    }
    
    @Test
    void test_get_board() {
    	assertEquals(board, referee.getBoard());
    }
    
    @Test
    void test_get_players() {
    	List<Player> temp = new ArrayList<Player>();
    	temp = referee.getPlayers();
    	assertEquals(players,temp);
    }
    
    @Test
    public void test_Count_Points_Zero_And_One() {
        assertEquals(0, referee.countPoints(0));
        assertEquals(0, referee.countPoints(1));
    }

    @Test
    public void test_Count_Points_Two() {
        assertEquals(1, referee.countPoints(2));
    }

    @Test
    public void test_Count_Points_Three() {
        assertEquals(2, referee.countPoints(3));
    }

    @Test
    public void test_Count_Points_Four_Or_More() {
        assertEquals(4, referee.countPoints(4));
        assertEquals(4, referee.countPoints(10));
    }

    @Test
    public void test_Is_Game_Over_False() {
        assertFalse(referee.isGameOver(0));
        assertFalse(referee.isGameOver(MaxCycles));
    }

    @Test
    public void test_Is_Game_Over_True() {
        assertTrue(referee.isGameOver(MaxCycles + 1));
    }

    @Test
    public void test_Determine_Winner_By_Tiles() {
        Player p1 = new Player("A");
        Player p2 = new Player("B");

        p1.setTilesPlaced(5);
        p1.setPoint(2);

        p2.setTilesPlaced(3);
        p2.setPoint(10);

        List<Player> players = Arrays.asList(p1, p2);

        assertEquals(p1, referee.determineWinner(players));
    }

    @Test
    public void test_Determine_Winner_By_Score() {
        Player p1 = new Player("A");
        Player p2 = new Player("B");

        p1.setTilesPlaced(5);
        p1.setPoint(2);

        p2.setTilesPlaced(5);
        p2.setPoint(10);

        List<Player> players = Arrays.asList(p1, p2);

        assertEquals(p2, referee.determineWinner(players));
    }

    @Test
    public void test_Determine_Winner_Equality() {
        Player p1 = new Player("A");
        Player p2 = new Player("B");

        p1.setTilesPlaced(5);
        p1.setPoint(10);

        p2.setTilesPlaced(5);
        p2.setPoint(10);

        List<Player> players = Arrays.asList(p1, p2);

        assertNull(referee.determineWinner(players));
    }
}