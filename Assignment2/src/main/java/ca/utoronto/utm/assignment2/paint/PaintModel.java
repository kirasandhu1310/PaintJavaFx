package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
    private final ArrayList<Shape> shapes = new ArrayList<>();

    public void addShape(Shape d) {
        if (d == null) return;
        shapes.add(d);
        fireChange();
    }

    /** undo last add essentially removing the most recently added shape
     */
    public Shape removeLast() {
        if (shapes.isEmpty()) {
            return null;
        }
        Shape shape = shapes.removeLast();
        fireChange();
        return shape;
    }

    /** Clear all shapes
     */
    public void clearAllShapes() {
        if (shapes.isEmpty()) {
            return;
        }

        shapes.clear();
        fireChange();
    }

    /** returns the live list */
    public ArrayList<Shape> getShapes() {
        return shapes;
    }

    private void fireChange() {
        setChanged();
        notifyObservers();
    }
}
