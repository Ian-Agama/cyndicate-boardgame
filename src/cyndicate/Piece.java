package cyndicate;

import java.awt.*;

public class Piece {
    private Colour color;
    public Piece(Colour color)
    {
        this.color= color;
    }

    public Colour getColor()
    {

        return color;

    }
    public boolean isMoveLegal( GameState state, Move move )
    {
        return true;
    }
    public void makeMove(GameState state, Move move) {
        state.setPiece(move.getEnd(), this);
        state.setPiece(move.getStart(), null);

    }
        @Override
        public String  toString(){
            return color == color.LIGHT ? "L": "D";
        }

}
