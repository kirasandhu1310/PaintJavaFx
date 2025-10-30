package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Represents an isosceles triangle defined by an apex and a dragged base point.
 * The base is mirrored horizontally around the apex's vertical axis.
 *
 * @author Kira Sandhu
 */
public class Triangle extends Shape {
    private Point apex;         // Top point of the triangle
    private Point dragPoint;    // Current mouse position during drag
    private PaintModel model;

    public Triangle(Point apex, PaintModel canvasModel) {
        super(canvasModel);
        this.apex = apex;
        this.dragPoint = apex;
    }

    @Override
    public void updateCanvas(MouseEvent e) {
        // Update the bottom vertex position as the mouse moves
        dragPoint = new Point(e.getX(), e.getY());

        // When mouse is released, finalize and add to model
        if (e.getEventType() == MouseEvent.MOUSE_RELEASED) {
            canvasModel.addShape(this);
        }
    }

    @Override
    public void drawShapes(GraphicsContext g2d) {
        System.out.println("Drawing triangle...");
        // Determine the base width using horizontal distance from apex to drag point
        double baseHalfWidth = Math.abs(dragPoint.x - apex.x);
        double baseY = dragPoint.y;

        // Compute the base corners (mirrored horizontally around apex)
        double leftBaseX = apex.x - baseHalfWidth;
        double rightBaseX = apex.x + baseHalfWidth;

        // Arrays for polygon drawing
        double[] xPoints = {apex.x, leftBaseX, rightBaseX};
        double[] yPoints = {apex.y, baseY, baseY};

// Set both fill and stroke colors
        g2d.setFill(Color.HOTPINK);
        g2d.setStroke(Color.HOTPINK);
        g2d.setLineWidth(2);

        // Fill the inside first, then outline it for crisp edges
        g2d.fillPolygon(xPoints, yPoints, 3);
        g2d.strokePolygon(xPoints, yPoints, 3);
    }
}


