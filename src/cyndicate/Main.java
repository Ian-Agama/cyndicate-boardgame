package cyndicate;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create a simple GameState with 8x8 board
        GameState gameState = new GameState(8, 8);

        // Place some initial pieces manually
        gameState.setPiece(new Position(0, 0), new Piece(Colour.LIGHT));
        gameState.setPiece(new Position(7, 7), new Piece(Colour.DARK));

        // Create board UI
        CyndicateBoard board = new CyndicateBoard(gameState);

        Scene scene = new Scene(board, 400, 400);
        primaryStage.setTitle("Cyndicate Game");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
