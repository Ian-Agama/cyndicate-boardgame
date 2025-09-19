package cyndicate;

public class Position {
    private int x , y;
    //computers position

    public Position(int arrayX, int arrayY )
    {
        this.x = arrayX;
        this.y = arrayY;
    }

    public Position ()
    {

    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}
