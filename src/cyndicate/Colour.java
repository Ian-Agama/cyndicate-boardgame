package cyndicate;

public enum Colour {
    LIGHT, DARK;
    public Colour opponent(){
        return this== LIGHT ? DARK : LIGHT;
    }
}
