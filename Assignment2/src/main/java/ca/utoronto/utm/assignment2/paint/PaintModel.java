package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;
import javafx.scene.paint.Color;
/**
 * Model stores all drawable objects
 *
 * @author Mahin Mia & Allan Chen
 */
public class PaintModel extends Observable {
    private final ArrayList<Drawable> drawables = new ArrayList<>();
    private Color currentColor = Color.BLACK;
    public void addDrawables(Drawable d) {
        if (d == null) return;
        drawables.add(d);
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

    /** Clear all drawables
     */
    public void clearAll() {
        if (drawables.isEmpty()) {
            return;
        }

        drawables.clear();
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
