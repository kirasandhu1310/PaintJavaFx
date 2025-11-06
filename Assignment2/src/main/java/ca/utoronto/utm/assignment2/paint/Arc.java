package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.StrokeLineCap;

/**
 * Arc Class to create arches
 *
 * @author Mahin Mia
 */

public class Arc extends Rectangle {
    private double startAngle = 0.0, extent = 180.0;
    private double thicknessRatio = 0.18;

    public Arc(Point firstCorner, Point secondCorner, PaintModel model, Color color) {
        super(firstCorner, secondCorner, model, color);
        updateAngles();
    }

    private void updateAngles() {
        if (getSecondCorner().y >= getFirstCorner().y) { startAngle = 0.0; extent = -180.0; }
        else { startAngle = 0.0; extent = 180.0; }
    }

    @Override public void setSecondCorner(Point p) { super.setSecondCorner(p); updateAngles(); }

    @Override
    public void updateCanvas(MouseEvent e) {
        setSecondCorner(new Point(e.getX(), e.getY()));
        if (MouseEvent.MOUSE_RELEASED.equals(e.getEventType())) this.canvasModel.addDrawables(this);
    }

    @Override
    public void draw(GraphicsContext g) {
        if (width <= 0 || height <= 0) return;

        double T = Math.max(4.0, Math.min(width, height) * thicknessRatio);
        Color main = color;
        Color light = main.deriveColor(0, 1, 1.15, 0.70);
        Color dark  = main.deriveColor(0, 1, 0.85, 0.55);

        // Main band
        g.save();
        g.setLineWidth(T);
        g.setLineCap(StrokeLineCap.ROUND);
        g.setStroke(main);
        g.strokeArc(topLeft.x, topLeft.y, width, height, startAngle, extent, ArcType.OPEN);
        g.restore();

    }
}
