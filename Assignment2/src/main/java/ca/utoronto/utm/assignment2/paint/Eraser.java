package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
/** Eraser class, just like a squiggle with a consistent color
 *
 * @author Allan Chen
 */
public class Eraser extends Squiggle {
    private final double thickness;
    public Eraser(Point start, PaintModel model, Color color) {
        super(start, model, Color.WHITE);
        this.thickness = model.getCurrentThickness();
    }
    // Override shape's apply style since it needs to be always clear
    @Override
    public void applyStyle(GraphicsContext context) {
        context.setLineWidth(thickness);
        context.setStroke(Color.WHITE);
        context.setFill(Color.WHITE);
    }
}
