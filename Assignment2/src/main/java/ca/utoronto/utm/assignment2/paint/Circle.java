package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class Circle extends Shape {
    private Point centre;
    private double radius;

    public Circle(Point centre, double radius, PaintModel model){
        super(model);
        this.centre = centre;
        this.radius = radius;
    }

    public Point getCentre() { return centre; }

    public void setCentre(Point centre) { this.centre = centre; }

    public double getRadius() { return radius; }

    public void setRadius(double radius) { this.radius = radius; }


    // Used Mahin Mia's implementation here
    @Override
    public void updateCanvas(MouseEvent mouseE) {
        // Preview the radius while dragging
        // Finalize and add the circle to the canvas
        double dx = mouseE.getX() - centre.x;
        double dy = mouseE.getY() - centre.y;
        double radius = Math.hypot(dx, dy);
        this.setRadius(radius);

        if (MouseEvent.MOUSE_RELEASED.equals(mouseE.getEventType())) {
            // Finalizing the circle
            this.setRadius(radius);
            this.canvasModel.addShape(this);
        }
    }

    @Override
    public void drawShapes(GraphicsContext g2d) {
        // Fill a green circle as per reference style
        g2d.setFill(Color.GREEN);
        double diameter = 2 * radius;
        g2d.fillOval(centre.x - radius, centre.y - radius, diameter, diameter);
    }
}
