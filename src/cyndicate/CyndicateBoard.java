package cyndicate;

import javafx.animation.PauseTransition;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import javax.swing.text.Position;

public class CyndicateBoard extends Pane {
    private static final int START = 30;
    private static final int END = 350;
    private static final int SIZE = END - START;
    private static final int CELLS = 8;
    private static final int STEP = SIZE / (CELLS - 1);

    private GameState gameState;
    private Position selectedPosition = null;

    public CyndicateBoard(GameState state) {
        this.gameState = state;
        drawBoard();
        renderPieces();

        setOnMouseClicked(e -> handleClick(e.getX(), e.getY()));
    }

    private void drawBoard() {
        // borders
        getChildren().addAll(
                createLine(START, START, END, START),
                createLine(START, END, END, END),
                createLine(START, START, START, END),
                createLine(END, START, END, END)
        );

        // grid
        for (int i = 1; i < CELLS - 1; i++) {
            getChildren().add(createLine(START + i * STEP, START, START + i * STEP, END));
            getChildren().add(createLine(START, START + i * STEP, END, START + i * STEP));
        }
    }

    private Line createLine(double startX, double startY, double endX, double endY) {
        Line line = new Line(startX, startY, endX, endY);
        line.setStroke(Color.BLACK);
        return line;
    }

    public void renderPieces() {
        getChildren().removeIf(node -> node instanceof CyndicatePiece);

        for (int x = 0; x < gameState.getBoardWidth(); x++) {
            for (int y = 0; y < gameState.getBoardHeight(); y++) {
                Piece piece = gameState.getPiece(new Position(x, y));
                if (piece != null) {
                    double screenX = START + x * STEP;
                    double screenY = END - y * STEP;
                    Color color = (piece.getColour() == Colour.LIGHT) ? Color.RED : Color.BLUE;

                    CyndicatePiece uiPiece = new CyndicatePiece(screenX, screenY, color);
                    getChildren().add(uiPiece);
                }
            }
        }
    }

    private void handleClick(double mouseX, double mouseY) {
        Position clickedPos = screenToBoard(mouseX, mouseY);
        if (clickedPos == null) return;

        if (selectedPosition == null) {
            Piece piece = gameState.getPiece(clickedPos);
            if (piece != null && piece.getColour() == gameState.getPlayerTurn()) {
                selectedPosition = clickedPos;
                highlightSquare(clickedPos, Color.YELLOW);
            }
        } else {
            Move move = new Move(selectedPosition, clickedPos);
            if (gameState.isMoveLegal(move)) {
                gameState.makeMove(move);
                gameState.endPlayerTurn();
            }
            selectedPosition = null;
            renderPieces();
        }
    }

    private Position screenToBoard(double mouseX, double mouseY) {
        int x = (int) Math.round((mouseX - START) / STEP);
        int y = (int) Math.round((END - mouseY) / STEP);
        if (x < 0 || x >= CELLS || y < 0 || y >= CELLS) return null;
        return new Position(x, y);
    }

    private void highlightSquare(Position pos, Color color) {
        double rectX = START + pos.getX() * STEP - STEP / 2.0;
        double rectY = END - pos.getY() * STEP - STEP / 2.0;

        Rectangle highlight = new Rectangle(rectX, rectY, STEP, STEP);
        highlight.setFill(color.deriveColor(1, 1, 1, 0.3));
        highlight.setStroke(Color.TRANSPARENT);

        getChildren().add(highlight);

        PauseTransition pause = new PauseTransition(Duration.seconds(0.5));
        pause.setOnFinished(e -> getChildren().remove(highlight));
        pause.play();
    }
}
