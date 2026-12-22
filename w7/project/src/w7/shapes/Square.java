package w7.shapes;

public final class Square extends Rectangle {    // immutable, so LSP holds
    public Square(double side) {
        super("square", side, side);
    }
}
