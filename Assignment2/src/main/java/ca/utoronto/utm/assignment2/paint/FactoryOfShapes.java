package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;

/** Responsible for handling the cases (javadoc will be updated to be proper later)
 *
 * @author Mahin Mia
 */
public class FactoryOfShapes {
    private PaintModel canvasModel;

    public FactoryOfShapes(PaintModel canvasModel) {
        this.canvasModel = canvasModel;
    }

    public Shape createShape(String mode, MouseEvent mouseClickEvent) {
        return switch (mode) {
            case "Circle" -> {
                Point centre = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Circle(centre, 0, this.canvasModel);
            }
            case "Rectangle" -> {
                Point firstCorner = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Rectangle(firstCorner, firstCorner, this.canvasModel);
            }
            case  "Square" -> {
                Point firstCorner = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Square(firstCorner, firstCorner, this.canvasModel);

            }
            case "Squiggle" -> {
                Point startPoint = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Squiggle(startPoint, this.canvasModel);
            }
            case "Oval" -> {  // Oval class added - Allan Chen
                Point firstCorner = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Oval(firstCorner, firstCorner, this.canvasModel);
            }
            case "Triangle" -> {
                Point apex = new Point(mouseClickEvent.getX(), mouseClickEvent.getY());
                yield new Triangle(apex, this.canvasModel);
            }
            default -> null;
        };
    }
}
