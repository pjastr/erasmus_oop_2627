package w8.copying;

public class Point implements Cloneable {        // marker: clone() is allowed
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point other) {                  // copy constructor (lecture 2)
        this(other.x, other.y);
    }

    public void move(int dx, int dy) {           // mutable
        x += dx;
        y += dy;
    }

    @Override
    public Point clone() {                       // public + covariant return type
        try {
            return (Point) super.clone();        // field-by-field copy
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);         // impossible: we are Cloneable
        }
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
