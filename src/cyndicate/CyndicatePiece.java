package cyndicate;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class CyndicatePiece extends Circle {
    private static final int RADIUS = 12;

    public CyndicatePiece(double centerX, double centerY, Color color) {
        super(centerX, centerY, RADIUS, color);
        setStroke(Color.BLACK);
    }
}