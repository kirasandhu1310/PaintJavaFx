package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class Polyline extends Shape {
    private final List<Point> points;
    private Point previewPoint;

    public Polyline(Point start, PaintModel model, Color color) {
        super(model, color);
        this.points = new ArrayList<>();
        this.points.add(start);
        this.previewPoint = start;
    }

    @Override
    public void updateCanvas(MouseEvent e) {
        Point current = new Point(e.getX(), e.getY());

        // Update preview as mouse moves or drags
        if (MouseEvent.MOUSE_MOVED.equals(e.getEventType()) ||
                MouseEvent.MOUSE_DRAGGED.equals(e.getEventType())) {
            previewPoint = current;
        }

        // Finalize the line on mouse release
        if (MouseEvent.MOUSE_RELEASED.equals(e.getEventType())) {
            points.add(current);
            previewPoint = null;
            canvasModel.addDrawables(this);
        }
    }

    @Override
    public void draw(GraphicsContext g) {
        g.setStroke(color);
        g.setFill(color);  // vertex
        g.setLineWidth(2);

        // Draw line (if at least 2 points exist)
        if (points.size() >= 2) {
            for (int i = 0; i < points.size() - 1; i++) {
                Point p1 = points.get(i);
                Point p2 = points.get(i + 1);
                g.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        // Draw preview line (if one exists)
        if (points.size() == 1 && previewPoint != null) {
            Point start = points.get(0);
            g.strokeLine(start.x, start.y, previewPoint.x, previewPoint.y);
        }

        // Draw vertex dots
        for (Point p : points) {
            g.fillOval(p.x - 3, p.y - 3, 6, 6);
        }
        if (previewPoint != null) {
            g.fillOval(previewPoint.x - 3, previewPoint.y - 3, 6, 6);
        }
    }
}
