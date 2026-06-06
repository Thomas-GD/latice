package latice.View;

import java.io.File;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import latice.Model.Board;
import latice.Model.Player;
import latice.Model.Position;
import latice.Model.Referee;
import latice.Model.SquareType;
import latice.Model.Tile;

public class View {

    private static final int    TILES_PER_TURN = 1;
    private static final int    RACK_MAX_SIZE  = 5;
    private static final double TILE_SIZE      = 50.0;

    private VBox     rootLayout;
    private GridPane boardGrid;
    private GridPane rackBand;
    private Text     currentPlayerLabel;
    private Text     turnCounterLabel;
    private Text     rackNameLabel;
    private HBox     rackTilesBox;
    private Text     scoreLabel;

    private final Referee referee;
    private final Board   board;
    private int           tilesRemaining;
    private int           turnCount;
    private final Stage stage;
    
    public View(Referee referee,Stage stage) {
        this.referee = referee;
        this.stage = stage;
        this.board = referee.getBoard();
        this.tilesRemaining = TILES_PER_TURN;
        this.turnCount = 0;

        rootLayout = new VBox(15);
        rootLayout.setAlignment(Pos.CENTER);
        rootLayout.setPadding(new Insets(15));
        //rootLayout.setStyle("-fx-background-color: #FFFFFF;");

        HBox topBar = buildTopBar();
        turnCounterLabel.setText("Tour n°" + turnCount);

        boardGrid = new GridPane();
        boardGrid.setHgap(2);
        boardGrid.setVgap(2);
        boardGrid.setAlignment(Pos.CENTER);

        rackBand = buildRackBand();

        Button passButton = new Button("Finir le tour");
        passButton.setStyle(
            "-fx-background-color: #e67e22; -fx-text-fill: black; " +
            "-fx-font-size: 14px; -fx-font-weight: bold; " +
            "-fx-background-radius: 8; -fx-padding: 8 20 8 20;"
        );
        passButton.setOnAction(e -> {
            Player current = referee.getCurrentPlayer();
            current.pool().drawRack(current.rack());
            referee.nextTurn();
            tilesRemaining = TILES_PER_TURN;
            turnCount++;

            if (referee.isGameOver(turnCount)) {
                showEndGame(referee.getPlayers());
            } else {
                refreshPlayerInfo(referee.getCurrentPlayer());
                displayBoard();
            }
        });
        
        Button ruleButton = new Button("Voir les règles");
        ruleButton.setStyle(
                "-fx-background-color: #e67e22; -fx-text-fill: black; " +
                "-fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-background-radius: 8; -fx-padding: 8 20 8 20;"
            );
            ruleButton.setOnAction(e -> {
                Scene currentGameScene = this.getScene(); 
                Scene rulesScene = RulesScene.create(stage, currentGameScene);
                stage.setScene(rulesScene);
                stage.setFullScreen(true);
            });
            
        HBox hbxButton = new HBox();
        hbxButton.getChildren().addAll(passButton,ruleButton);
        hbxButton.setSpacing(10);
        hbxButton.setAlignment(Pos.CENTER);
        
        

        rootLayout.getChildren().addAll(topBar, boardGrid, rackBand, hbxButton);
        //Image bgImage = new Image("file:C:\\Users\\thoma\\Pictures\\Background.png");
        Image bgImage = new Image(getClass().getResourceAsStream("/images/Background.png"));
        BackgroundImage bg = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, true)
        );

        rootLayout.setBackground(new Background(bg));
        
    }

    private HBox buildTopBar() {
        currentPlayerLabel = new Text();
        currentPlayerLabel.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: bold; -fx-fill: white;");

        turnCounterLabel = new Text();
        turnCounterLabel.setStyle(
            "-fx-font-size: 20px; -fx-font-weight: bold; -fx-fill: white;");


        StackPane turnPane = new StackPane(turnCounterLabel);
        turnPane.setAlignment(Pos.CENTER);

        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER);
        topBar.getChildren().addAll(currentPlayerLabel, turnPane);
        return topBar;
    }

    private GridPane buildRackBand() {
        GridPane grid = new GridPane();
        grid.setStyle("-fx-background-color: #081256; -fx-background-radius: 10;");
        grid.setPadding(new Insets(10));
        grid.setAlignment(Pos.CENTER);

        ColumnConstraints colName = new ColumnConstraints();
        colName.setPrefWidth(120);
        colName.setMinWidth(120);
        colName.setMaxWidth(120);
        colName.setHalignment(javafx.geometry.HPos.CENTER);

        ColumnConstraints colTiles = new ColumnConstraints();
        colTiles.setPrefWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));
        colTiles.setMinWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));
        colTiles.setMaxWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));
        colTiles.setHalignment(javafx.geometry.HPos.CENTER);

        ColumnConstraints colScore = new ColumnConstraints();
        colScore.setPrefWidth(120);
        colScore.setMinWidth(120);
        colScore.setMaxWidth(120);
        colScore.setHalignment(javafx.geometry.HPos.CENTER);

        grid.getColumnConstraints().addAll(colName, colTiles, colScore);

        rackNameLabel = new Text();
        rackNameLabel.setStyle(
            "-fx-font-size: 16px; -fx-font-weight: bold; -fx-fill: white;");

        rackTilesBox = new HBox(10);
        rackTilesBox.setAlignment(Pos.CENTER);
        rackTilesBox.setPrefWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));
        rackTilesBox.setMinWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));
        rackTilesBox.setMaxWidth(RACK_MAX_SIZE * (TILE_SIZE + 10));

        scoreLabel = new Text();
        scoreLabel.setStyle(
            "-fx-font-size: 16px; -fx-font-weight: bold; -fx-fill: white;");

        grid.add(rackNameLabel, 0, 0);
        grid.add(rackTilesBox,  1, 0);
        grid.add(scoreLabel,    2, 0);

        return grid;
    }

    private Image loadImage(String fileName) {
        String path = System.getProperty("user.home") + "\\Pictures\\" + fileName;
        Image img = new Image(new File(path).toURI().toString());
        if (img.isError()) {
            System.out.println("ERREUR image : " + path + " -> " + img.getException().getMessage());
        }
        return img;
    }

    public VBox getRootLayout() {
        return rootLayout;
    }

    public void displayCurrentPlayer(Player player) {
        currentPlayerLabel.setText("Tour de : " + player.getName());
        turnCounterLabel.setText("Tour n°" + turnCount);
    }

    private void refreshPlayerInfo(Player player) {
        currentPlayerLabel.setText("Tour de : " + player.getName());
        turnCounterLabel.setText("Tour n°" + turnCount);
        rackNameLabel.setText(player.getName() + " :");
        scoreLabel.setText(player.getPoint() + " pts");
        buildRackTiles(player);
    }

    public void displayBoard() {
        boardGrid.getChildren().clear();
        int size = Board.SIZE;

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                Position pos = new Position(row, col);

                SquareType type = board.getSquareType(pos);
                String bgFileName;
                switch (type) {
                    case MOON: bgFileName = "bg_moon.png"; break;
                    case SUN:  bgFileName = "bg_sun.png";  break;
                    default:   bgFileName = "bg_sea.png";  break;
                }

                StackPane cell = buildCell(pos, bgFileName, board.getTile(pos));
                installDropTarget(cell, pos);
                boardGrid.add(cell, col, row);
            }
        }
    }

    public void displayBoard(Board ignored) {
        displayBoard();
    }

    private StackPane buildCell(Position pos, String bgFileName, Tile tile) {
        StackPane stack = new StackPane();
        stack.setPrefSize(TILE_SIZE, TILE_SIZE);

        try {
            ImageView bg = new ImageView(loadImage(bgFileName));
            bg.setFitWidth(TILE_SIZE);
            bg.setFitHeight(TILE_SIZE);
            stack.getChildren().add(bg);
        } catch (Exception e) {
            Rectangle fallback = new Rectangle(TILE_SIZE, TILE_SIZE, Color.ROYALBLUE);
            fallback.setStroke(Color.DARKBLUE);
            stack.getChildren().add(fallback);
        }

        if (tile != null) {
            try {
                ImageView tView = new ImageView(loadImage(buildTileFileName(tile)));
                tView.setFitWidth(TILE_SIZE);
                tView.setFitHeight(TILE_SIZE);
                stack.getChildren().add(tView);
            } catch (Exception e) {
            }
        }

        return stack;
    }

    private void installDropTarget(StackPane cell, Position pos) {
        cell.setOnDragOver((DragEvent e) -> {
            if (tilesRemaining > 0
                    && board.getTile(pos) == null
                    && e.getDragboard().hasString()) {
                e.acceptTransferModes(TransferMode.MOVE);
                cell.setStyle("-fx-background-color: rgba(0,200,0,0.35);");
            }
            e.consume();
        });

        cell.setOnDragExited((DragEvent e) -> {
            cell.setStyle("");
            e.consume();
        });

        cell.setOnDragDropped((DragEvent e) -> {
            Dragboard db = e.getDragboard();
            boolean ok = false;

            if (tilesRemaining > 0 && db.hasString()) {
                try {
                    int rackIndex = Integer.parseInt(db.getString());
                    Player current = referee.getCurrentPlayer();
                    Tile tile = current.rack().get(rackIndex);

                    boolean valid = referee.validatePlacement(tile, pos);

                    if (valid) {
                        board.placeTile(pos, tile);
                        current.rack().remove(rackIndex);
                        current.addPoint(referee.countPoints(referee.countAdjacentTiles(pos),referee.getBoard().getSquareType(pos).getCode()));
                        current.setTilesPlaced(current.getTilesPlaced() + 1);
                        tilesRemaining--;
                        displayBoard();
                        displayRack(current);
                        ok = true;
                    } else {
                        currentPlayerLabel.setText(
                            "Placement invalide ! Tour de : " + current.getName());
                    }
                } catch (NumberFormatException ignored) {}
            }

            cell.setStyle("");
            e.setDropCompleted(ok);
            e.consume();
        });
    }

    public void displayRack(Player player) {
        rackNameLabel.setText(player.getName() + " :");
        scoreLabel.setText(player.getPoint() + " pts");
        buildRackTiles(player);
    }

    private void buildRackTiles(Player player) {
        rackTilesBox.getChildren().clear();

        for (int i = 0; i < player.rack().getSize(); i++) {
            Tile tile = player.rack().get(i);
            String tileFileName = buildTileFileName(tile);

            try {
                ImageView imageView = new ImageView(loadImage(tileFileName));
                imageView.setFitWidth(TILE_SIZE);
                imageView.setFitHeight(TILE_SIZE);
                installDragSource(imageView, i);
                rackTilesBox.getChildren().add(imageView);
            } catch (Exception e) {
                System.err.println("Image introuvable : " + tileFileName);
                Rectangle fallback = new Rectangle(TILE_SIZE, TILE_SIZE, Color.LIGHTGRAY);
                fallback.setStroke(Color.RED);
                installDragSource(fallback, i);
                rackTilesBox.getChildren().add(fallback);
            }
        }
    }

    private void installDragSource(ImageView imageView, int rackIndex) {
        imageView.setOnDragDetected(e -> {
            if (tilesRemaining <= 0) {
                e.consume();
                return;
            }
            Dragboard db = imageView.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(String.valueOf(rackIndex));
            db.setContent(content);
            db.setDragView(imageView.snapshot(null, null));
            imageView.setOpacity(0.4);
            e.consume();
        });

        imageView.setOnDragDone(e -> {
            imageView.setOpacity(1.0);
            e.consume();
        });
    }

    private void installDragSource(Rectangle rect, int rackIndex) {
        rect.setOnDragDetected(e -> {
            if (tilesRemaining <= 0) {
                e.consume();
                return;
            }
            Dragboard db = rect.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString(String.valueOf(rackIndex));
            db.setContent(content);
            rect.setOpacity(0.4);
            e.consume();
        });

        rect.setOnDragDone(e -> {
            rect.setOpacity(1.0);
            e.consume();
        });
    }

    private void showEndGame(List<Player> players ) {
        Player winner = referee.determineWinner(players);

        StringBuilder sb = new StringBuilder("Résultats finaux\n\n");
        for (Player p : referee.getPlayers()) {
            sb.append(p.getName())
              .append(" : ").append(p.getTilesPlaced()).append(" tuiles posées")
              .append(" | ").append(p.getPoint()).append(" pts\n");
        }
        sb.append("\n");
        sb.append(winner != null
            ? winner.getName() + " remporte la partie !"
            : "égalité !");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin de partie");
        alert.setHeaderText("La partie est terminé !");
        alert.setContentText(sb.toString());
        alert.showAndWait();
    }

    private String buildTileFileName(Tile tile) {
        String shapeStr  = tile.getShape().getCode().toLowerCase();
        String colorCode = tile.getColor().getCode();
        return shapeStr + "_" + colorCode + ".png";
    }
    
    public Scene getScene() {
        return rootLayout.getScene();
    }

    public void handleDragAndDrop() {
    }
}