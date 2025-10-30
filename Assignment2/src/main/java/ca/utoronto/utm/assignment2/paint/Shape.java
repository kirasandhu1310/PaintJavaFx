package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;

/** Abstract class that contains the methods that every single shape must implement
 *
 * @author Mahin Mia
 */
public abstract class Shape {
    public static String [] shapes = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline", "Oval", "Triangle"};
    protected final PaintModel canvasModel;

    public Shape(PaintModel canvasModel) {
        this.canvasModel = canvasModel;
    }

    // Abstract methods that all the shapes will need to implement
    // Update will handle drawing the shape on the canvas
    public abstract void updateCanvas(MouseEvent e);

    // Will handle actually drawing the shape
    public abstract void drawShapes(GraphicsContext context);
}
