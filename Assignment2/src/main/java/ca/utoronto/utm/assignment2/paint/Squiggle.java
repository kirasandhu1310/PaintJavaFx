package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class Squiggle extends Shape {
    private final ArrayList<Point> stroke = new ArrayList<>();
    private boolean finalized = false;

    public Squiggle(Point start, PaintModel model, Color color) { super(model, color); stroke.add(start); }

    public List<Point> getPoints() {
        return stroke;
    }
    public boolean isFinalized() {
        return finalized;
    }

    @Override
    public void updateCanvas(MouseEvent mouseE) {
        Point point = new Point(mouseE.getX(), mouseE.getY());
        if (MouseEvent.MOUSE_DRAGGED.equals(mouseE.getEventType())) {
            stroke.add(point);
        }
        else if (MouseEvent.MOUSE_RELEASED.equals(mouseE.getEventType())) {
            stroke.add(point);
            if (!finalized) {
                finalized = true;
                canvasModel.addDrawables(this);
            }
        }
    }

    @Override
    public void draw(GraphicsContext g2d) {
        g2d.setStroke(color);
        for (int i = 0; i < stroke.size() - 1; i++) {
            Point a = stroke.get(i), b = stroke.get(i + 1);
            g2d.strokeLine(a.x, a.y, b.x, b.y);
        }
    }
}
