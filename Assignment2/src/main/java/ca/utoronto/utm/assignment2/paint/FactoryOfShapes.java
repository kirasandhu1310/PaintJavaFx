package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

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

        return switch (mode) {
            case "Circle" -> new Circle(click, 0.0, model);
            case "Rectangle" -> new Rectangle(click, click, model);
            case "Square" -> new Square(click, click, model);
            case "Squiggle" -> new Squiggle(click, model);
            case "Oval" -> new Oval(click, click, model);
            case "Triangle" -> new Triangle(click, model);
            default -> null;
        };
    }
}
