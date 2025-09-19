package cyndicate;

public class Move {
    private Position start, end;
    public Move(Position start, Position end) { this.start = start; this.end = end; }
    public int getX1() { return start.getX(); }
    public int getY1() { return start.getY(); }
    public int getX2() { return end.getX(); }
    public int getY2() { return end.getY(); }
    public Position getStart() { return start; }
    public Position getEnd() { return end; }
}