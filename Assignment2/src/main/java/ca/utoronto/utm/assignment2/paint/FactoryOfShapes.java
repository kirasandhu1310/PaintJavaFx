package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

/**
 * Creates and returns a new Shape object
 * based on the current drawing mode selected by the user.
 */
public class FactoryOfShapes {
    private final PaintModel model;

    public FactoryOfShapes(PaintModel model) {
        this.model = model;
    }

    public Shape createShape(String mode, MouseEvent e) {
        if (mode == null || e == null) {
            return null;
        }

        Point click = new Point(e.getX(), e.getY());
        Color color = model.getCurrentColor();
        return switch (mode) {
            case "Circle" -> new Circle(click, 0.0, model, color);
            case "Rectangle" -> new Rectangle(click, click, model, color);
            case "Square" -> new Square(click, click, model, color);
            case "Squiggle" -> new Squiggle(click, model, color);
            case "Polyline" -> new Polyline(click, model, color);
            case "Oval" -> new Oval(click, click, model, color);
            case "Triangle" -> new Triangle(click, model, color);
            case "Arc" -> new Arc(click, click, model, color);
            case "Eraser" -> new Eraser(click, model, color);
            default -> null;
        };
    }
}
