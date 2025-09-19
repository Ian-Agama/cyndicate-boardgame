package cyndicate;

public class GameState {
    private Piece[][] squares;
    private Colour playerTurn = Colour.LIGHT;

    public GameState(int w, int h) { squares = new Piece[w][h]; }

    public boolean isMoveLegal(Move move) {
        Piece piece = getPiece(move.getStart());
        return piece != null && piece.getColour() == playerTurn && piece.isMoveLegal(this, move);
    }
    public void makeMove(Move move) { getPiece(move.getStart()).makeMove(this, move); }
    public void endPlayerTurn() { playerTurn = playerTurn.opponent(); }
    public Colour getPlayerTurn() { return playerTurn; }
    public Piece getPiece(Position p) { return squares[p.getX()][p.getY()]; }
    public void setPiece(Position p, Piece piece) { squares[p.getX()][p.getY()] = piece; }
    public int getBoardWidth() { return squares.length; }
    public int getBoardHeight() { return squares[0].length; }
}
