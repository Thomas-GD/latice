package latice.View;

import java.io.File;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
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
import latice.Model.Board;
import latice.Model.Player;
import latice.Model.Position;
import latice.Model.Referee;
import latice.Model.SquareType;
import latice.Model.Tile;

public class View {

    private static final String DRAG_RACK_INDEX = "rack_index";
    private static final int TILES_PER_TURN = 1;

    private VBox     rootLayout;
    private GridPane boardGrid;
    private HBox     rackBox;
    private Text     currentPlayerLabel;
    private final Referee referee;
    private int      tilesRemaining;

    public View(Referee referee) {
        this.referee = referee;
        this.tilesRemaining = TILES_PER_TURN;

        rootLayout = new VBox(15);
        rootLayout.setAlignment(Pos.CENTER);
        rootLayout.setPadding(new Insets(15));
        rootLayout.setStyle("-fx-background-color: #FFFFFF;");

        currentPlayerLabel = new Text();
        currentPlayerLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-fill: black;");

        boardGrid = new GridPane();
        boardGrid.setHgap(2);
        boardGrid.setVgap(2);
        boardGrid.setAlignment(Pos.CENTER);

        rackBox = new HBox(10);
        rackBox.setAlignment(Pos.CENTER);
        rackBox.setPadding(new Insets(10));
        rackBox.setStyle("-fx-background-color: #081256; -fx-background-radius: 10;");

        Button passButton = new Button("Finir le tour ⏭");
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
            displayRack(referee.getCurrentPlayer());
            displayCurrentPlayer(referee.getCurrentPlayer());
        });

        rootLayout.getChildren().addAll(
            currentPlayerLabel,
            boardGrid,
            rackBox,
            passButton
        );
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
    }

    public void displayBoard(Board board) {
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
                installDropTarget(cell, pos, board);
                boardGrid.add(cell, col, row);
            }
        }
    }

    private StackPane buildCell(Position pos, String bgFileName, Tile tile) {
        StackPane stack = new StackPane();
        stack.setPrefSize(50, 50);

        try {
            ImageView bg = new ImageView(loadImage(bgFileName));
            bg.setFitWidth(50);
            bg.setFitHeight(50);
            stack.getChildren().add(bg);
        } catch (Exception e) {
            Rectangle fallback = new Rectangle(50, 50, Color.ROYALBLUE);
            fallback.setStroke(Color.DARKBLUE);
            stack.getChildren().add(fallback);
        }

        if (tile != null) {
            try {
                ImageView tView = new ImageView(loadImage(buildTileFileName(tile)));
                tView.setFitWidth(50);
                tView.setFitHeight(50);
                stack.getChildren().add(tView);
            } catch (Exception e) {
            }
        }

        return stack;
    }

    private void installDropTarget(StackPane cell, Position pos, Board board) {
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
                    Tile tile = current.getRack().get(rackIndex);

                    boolean valid = referee.validatePlacement(tile, pos);

                    if (valid) {
                        board.placeTile(pos, tile);
                        current.getRack().remove(rackIndex);
                        tilesRemaining--;
                        displayBoard(board);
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
        rackBox.getChildren().clear();

        Text nameLabel = new Text(player.getName() + " : ");
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-fill: white;");
        rackBox.getChildren().add(nameLabel);

        for (int i = 0; i < player.getRack().size(); i++) {
            Tile tile = player.getRack().get(i);
            String tileFileName = buildTileFileName(tile);

            try {
                ImageView imageView = new ImageView(loadImage(tileFileName));
                imageView.setFitWidth(50);
                imageView.setFitHeight(50);
                installDragSource(imageView, i);
                rackBox.getChildren().add(imageView);
            } catch (Exception e) {
                System.err.println("Image introuvable : " + tileFileName);
                Rectangle fallback = new Rectangle(50, 50, Color.LIGHTGRAY);
                fallback.setStroke(Color.RED);
                installDragSource(fallback, i);
                rackBox.getChildren().add(fallback);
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

    private String buildTileFileName(Tile tile) {
        String shapeStr  = tile.getShape().getCode().toLowerCase();
        String colorCode = tile.getColor().getCode();
        return shapeStr + "_" + colorCode + ".png";
    }

    public void handleDragAndDrop() {
    }
}