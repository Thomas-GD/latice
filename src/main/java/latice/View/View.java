package latice.View;

import java.io.File;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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

    private VBox     rootLayout;
    private GridPane boardGrid;
    private HBox     rackBox;
    private Text     currentPlayerLabel;

    public View(Referee referee) {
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

        Button passButton = new Button("Passer le tour ⏭");
        passButton.setStyle(
            "-fx-background-color: #e67e22; -fx-text-fill: black; " +
            "-fx-font-size: 14px; -fx-font-weight: bold; " +
            "-fx-background-radius: 8; -fx-padding: 8 20 8 20;"
        );
        passButton.setOnAction(e -> {
            referee.nextTurn();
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
                    case MOON:
                        bgFileName = "bg_moon.png";
                        break;
                    case SUN:
                        bgFileName = "bg_sun.png";
                        break;
                    default:
                        bgFileName = "bg_sea.png";
                        break;
                }

                try {
                    Image cellImg = loadImage(bgFileName);
                    ImageView cellView = new ImageView(cellImg);
                    cellView.setFitWidth(50);
                    cellView.setFitHeight(50);

                    Tile tile = board.getTile(pos);
                    if (tile != null) {
                        String tileFileName = buildTileFileName(tile);
                        try {
                            Image tImg = loadImage(tileFileName);
                            ImageView tView = new ImageView(tImg);
                            tView.setFitWidth(50);
                            tView.setFitHeight(50);
                            StackPane stack = new StackPane(cellView, tView);
                            boardGrid.add(stack, col, row);
                        } catch (Exception ex) {
                            boardGrid.add(cellView, col, row);
                        }
                    } else {
                        boardGrid.add(cellView, col, row);
                    }

                } catch (Exception e) {
                    Rectangle fallback = new Rectangle(50, 50, Color.ROYALBLUE);
                    fallback.setStroke(Color.DARKBLUE);
                    boardGrid.add(fallback, col, row);
                }
            }
        }
    }

    public void displayRack(Player player) {
        rackBox.getChildren().clear();

        Text nameLabel = new Text(player.getName() + " : ");
        nameLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-fill: white;");
        rackBox.getChildren().add(nameLabel);

        for (Tile tile : player.getRack()) {
            String tileFileName = buildTileFileName(tile);
            try {
                Image tileImage = loadImage(tileFileName);
                ImageView imageView = new ImageView(tileImage);
                imageView.setFitWidth(50);
                imageView.setFitHeight(50);
                rackBox.getChildren().add(imageView);
            } catch (Exception e) {
                System.err.println("Image introuvable : " + tileFileName);
                Rectangle fallback = new Rectangle(50, 50, Color.LIGHTGRAY);
                fallback.setStroke(Color.RED);
                rackBox.getChildren().add(fallback);
            }
        }
    }

    private String buildTileFileName(Tile tile) {
        String shapeStr  = tile.getShape().getCode().toLowerCase();
        String colorCode = tile.getColor().getCode();
        return shapeStr + "_" + colorCode + ".png";
    }

    public void handleDragAndDrop() {
    }
}