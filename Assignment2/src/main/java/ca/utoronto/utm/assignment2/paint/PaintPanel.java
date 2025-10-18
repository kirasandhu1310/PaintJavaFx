package ca.utoronto.utm.assignment2.paint;
import javafx.scene.canvas.Canvas;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements EventHandler<MouseEvent>, Observer {
    private String mode = "Circle";
    private PaintModel model;

    private Point pendingCentre = null; // Memory for remembering where the user clicked first

    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model = model;
        this.model.addObserver(this);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);

        redraw(); // Ensures that the canvas is cleared and painted white from the start
    }

    /**
     * Controller aspect of this
     */
    public void setMode(String mode) {
        this.mode = mode;
        System.out.println(this.mode);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        // Later when we learn about inner classes...
        // https://docs.oracle.com/javafx/2/events/DraggablePanelsExample.java.htm

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();

        // "Circle", "Rectangle", "Square", "Squiggle", "Polyline"
        switch (this.mode) {
            case "Circle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Circle");

                    pendingCentre = new Point(mouseEvent.getX(), mouseEvent.getY());


                    Point centre = new Point(mouseEvent.getX(), mouseEvent.getY());
                    this.circle = new Circle(centre, 0);

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_MOVED)) {

                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {

                    // Releasing defines radius
                    if (pendingCentre != null) {
                        double dx = mouseEvent.getX() - pendingCentre.x;
                        double dy = mouseEvent.getY() - pendingCentre.y;
                        double r = Math.sqrt(dx * dx + dy * dy);
                        if (r > 0) {
                            Circle c = new Circle(pendingCentre, (int) Math.round(r));
                            this.model.addCircle(c);
                            System.out.println("Added Circle");
                        }
                        pendingCentre = null;

                    if (this.circle != null) {
                        // Problematic notion of radius and centre!!
                        double radius = Math.abs(this.circle.getCentre().x - mouseEvent.getX());
                        this.circle.setRadius(radius);
                        this.model.addCircle(this.circle);
                        System.out.println("Added Circle");
                        this.circle = null;

                    }
                }

                break;
            case "Rectangle":
                break;
            case "Square":
                break;
            case "Squiggle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    this.model.startSquiggle();
                    this.model.addPointToCurrent(new Point(mouseEvent.getX(), mouseEvent.getY()));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    this.model.addPointToCurrent(new Point(mouseEvent.getX(), mouseEvent.getY()));
                } else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    this.model.endCurrentSquiggle();
                }
                break;
            case "Polyline":
                break;
            default:
                break;
        }
    }

    @Override
    public void update(Observable o, Object arg) {

                redraw();
    }

    /**
     * Repaints the entire canvas using the current state of the model as reference
     * This method has been seperated from update() so that update() can decide when to repaint
     * Meanwhile redraw() handles how the actual drawing will be done
     *
     * @author Mahin Mia
     */
    private void redraw() {
        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        // Draw Lines
        ArrayList<Point> points = this.model.getPoints();

        g2d.setFill(Color.RED);
        for(int i=0;i<points.size()-1; i++){
            Point p1=points.get(i);
            Point p2=points.get(i+1);
            g2d.strokeLine(p1.x,p1.y,p2.x,p2.y);
        }

        // Draw Circles
        ArrayList<Circle> circles = this.model.getCircles();

        g2d.setFill(Color.GREEN);
        for(Circle c : circles){
            double x = c.getCentre().x;
            double y = c.getCentre().y;
            double radius = c.getRadius();
            g2d.fillOval(x - radius, y - radius, 2 * radius, 2 * radius);

        GraphicsContext g2d = this.getGraphicsContext2D();
        g2d.clearRect(0, 0, this.getWidth(), this.getHeight());
        // Draw Lines
        ArrayList<Point> points = this.model.getPoints();

        g2d.setFill(Color.RED);
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }

        // Draw Circles
        ArrayList<Circle> circles = this.model.getCircles();

        g2d.setFill(Color.GREEN);
        for (Circle c : this.model.getCircles()) {
            double x = c.getCentre().x;
            double y = c.getCentre().y;
            double radius = c.getRadius();
            g2d.fillOval(x, y, radius, radius);
        }
        // Draw all completed squiggles
        g2d.setStroke(Color.RED);
        for (ArrayList<Point> squiggle : this.model.getSquiggles()) {
            for (int i = 0; i < squiggle.size() - 1; i++) {
                Point p1 = squiggle.get(i);
                Point p2 = squiggle.get(i + 1);
                g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }
        }

        // Draw the current squiggle (in-progress)
        ArrayList<Point> current = this.model.getCurrentSquiggle();
        if (current != null) {
            for (int i = 0; i < current.size() - 1; i++) {
                Point p1 = current.get(i);
                Point p2 = current.get(i + 1);
                g2d.strokeLine(p1.x, p1.y, p2.x, p2.y);
            }

        }
    }
}

