package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;

/** Base class for all shapes, now implements Drawables
 *
 * @author Mahin Mia & Allan Chen
 */
public abstract class Shape implements Drawable {
    public static String[] shapes = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline", "Oval", "Triangle" };
    protected final PaintModel canvasModel;

    public Shape(PaintModel canvasModel) {
        this.canvasModel = canvasModel;
    }

    // Abstract methods that all the shapes will need to implement
    // Update will handle drawing the shape on the canvas
    public abstract void updateCanvas(MouseEvent e);

    // Will handle actually drawing the shape
    public abstract void draw(GraphicsContext context);
}
