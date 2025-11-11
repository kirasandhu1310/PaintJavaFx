package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/** Base class for all shapes, now implements Drawables
 *
 * @author Mahin Mia & Allan Chen
 */
public abstract class Shape implements Drawable {
    public static String[] shapes = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline", "Oval", "Triangle", "Arc", "Eraser"};
    protected final PaintModel canvasModel;
    protected Color color;
    protected double thickness;
    protected boolean isFilled;

    public Shape(PaintModel canvasModel, Color color) {
        this.canvasModel = canvasModel;
        this.color = color;
        this.thickness = canvasModel.getCurrentThickness();
        this.isFilled = canvasModel.isFilled();

    }
    public void applyStyle(GraphicsContext context) {
        context.setLineWidth(thickness);
        context.setStroke(Color.BLACK);
        context.setFill(color);
        if (thickness == 0){
            context.setStroke(Color.TRANSPARENT);
        }
        if (isFilled){
            context.setFill(color);
        }
        else{
            context.setFill(Color.TRANSPARENT);
        }
    }
    // Abstract methods that all the shapes will need to implement
    // Update will handle drawing the shape on the canvas
    public abstract void updateCanvas(MouseEvent e);

    // Will handle actually drawing the shape
    public abstract void draw(GraphicsContext context);
}
