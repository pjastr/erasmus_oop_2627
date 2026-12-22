package w8.copying;

import java.util.Arrays;

public class Polyline implements Cloneable {
    private String name;                         // immutable object: sharing is safe
    private Point[] points;                      // mutable array of mutable objects

    public Polyline(String name, Point... points) {
        this.name = name;
        this.points = points;
    }

    public Polyline(Polyline other) {            // copy constructor: deep
        this.name = other.name;
        this.points = new Point[other.points.length];
        for (int i = 0; i < points.length; i++) {
            this.points[i] = new Point(other.points[i]);
        }
    }

    public void rename(String name) { this.name = name; }
    public Point get(int i) { return points[i]; }
    public void set(int i, Point p) { points[i] = p; }

    public Polyline shallowCopy() {              // level 1: fields only
        try {
            return (Polyline) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public Polyline arrayCopy() {                // level 2: own array,
        Polyline copy = shallowCopy();           //          shared points
        copy.points = points.clone();
        return copy;
    }

    @Override
    public Polyline clone() {                    // level 3: deep copy
        Polyline copy = shallowCopy();
        copy.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            copy.points[i] = points[i].clone();
        }
        return copy;
    }

    @Override
    public String toString() {
        return name + Arrays.toString(points);
    }
}
