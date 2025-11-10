package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;
import javafx.scene.paint.Color;
import java.util.List;
import java.util.Stack;
/**
 * Model stores all drawable objects
 *
 * @author Mahin Mia & Allan Chen
 */
public class PaintModel extends Observable {
    private final ArrayList<Drawable> drawables = new ArrayList<>();
    private Color currentColor = Color.BLACK;
    private Stack<Drawable> undoStack = new Stack<>();
    private Stack<Drawable> redoStack = new Stack<>();
    public void addDrawables(Drawable d) {
        if (d == null) return;
        drawables.add(d);
        undoStack.push(d);
        redoStack.clear();
        fireChange();
    }


    /** undo last add essentially removing the most recently added drawables
     */
    public Drawable removeLast() {
        if (drawables.isEmpty()) {
            return null;
        }
        Drawable drawable = drawables.remove(drawables.size()-1);
        fireChange();
        return drawable;
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            Drawable last = undoStack.pop();
            drawables.remove(last);
            redoStack.push(last);
            fireChange();
        }
    }
    public void redo() {
        if (!redoStack.isEmpty()) {
            Drawable shape = redoStack.pop();
            drawables.add(shape);
            undoStack.push(shape);
            fireChange();
        }
    }

    /** Clear all drawables
     */
    public void clearAll() {
        if (drawables.isEmpty()) {
            return;
        }

        drawables.clear();
        undoStack.clear();
        redoStack.clear();
        fireChange();
    }

    /** returns the live list */
    public ArrayList<Drawable> getDrawables() {
        return drawables;
    }

    private void fireChange() {
        setChanged();
        notifyObservers();
    }

    private double currentThickness = 0.0;

    public void setCurrentThickness(double thickness) {
        this.currentThickness = thickness;
    }

    public double getCurrentThickness() {
        return this.currentThickness;
    }

    private boolean isFilled = true;
    public void setFilled(boolean filled) {
        this.isFilled = filled;
    }
    public boolean isFilled() {
        return this.isFilled;
    }

    public void setCurrentColor(Color color) {this.currentColor = color;}

    public Color getCurrentColor() {return currentColor;}

}
