package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
/** Subclass of shape, creates an oval within a rectangle
 *
 * @author Allan Chen
 */
// Allan's Implementation of oval
public class Oval extends Rectangle {

    public Oval(Point firstCorner, Point secondCorner, PaintModel model, Color color) {
        super(firstCorner, secondCorner, model, color);
    }
    // Uses all of rectangle's methods expect drawShapes
    @Override
    public void draw(GraphicsContext g2d) {
        applyStyle(g2d);

        g2d.fillOval(this.topLeft.x, this.topLeft.y, this.width, this.height);

        g2d.strokeOval(this.topLeft.x, this.topLeft.y, this.width, this.height);
    }
}

