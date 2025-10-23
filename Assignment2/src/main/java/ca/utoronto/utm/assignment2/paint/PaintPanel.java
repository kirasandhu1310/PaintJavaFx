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
    private String mode="";
    private PaintModel model;

    private boolean drawingCircle = false;
    private Double previewRadius = null; // Live radius while dragging
    private Point pendingCentre = null; // Memory for remembering where the user clicked first
    private Point pendingCorner = null;        // The first corner when mouse press
    private Point currentMousePoint = null;    // The current drag position


    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model=model;
        this.model.addObserver(this);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);
        this.addEventHandler(MouseEvent.MOUSE_MOVED, this);
        this.addEventHandler(MouseEvent.MOUSE_CLICKED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);

        redraw(); // Ensures that the canvas is cleared and painted white from the start
    }
    /**
     *  Controller aspect of this
     */
    public void setMode(String mode){
        this.mode=mode;
        System.out.println(this.mode);
    }

    @Override
    public void handle(MouseEvent mouseEvent) {
        // Later when we learn about inner classes...
        // https://docs.oracle.com/javafx/2/events/DraggablePanelsExample.java.htm

        EventType<MouseEvent> mouseEventType = (EventType<MouseEvent>) mouseEvent.getEventType();

        // "Circle", "Rectangle", "Square", "Squiggle", "Polyline"
        switch(this.mode){
            case "Circle":
                if(mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    System.out.println("Started Circle");
                    pendingCentre = new Point(mouseEvent.getX(), mouseEvent.getY());
                    previewRadius = 0.0;
                    drawingCircle = true;
                    redraw();

                } else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    if (drawingCircle && pendingCentre != null) {
                        double dx = mouseEvent.getX() - pendingCentre.x;
                        double dy = mouseEvent.getY() - pendingCentre.y;
                        previewRadius = Math.hypot(dx, dy);
                        redraw();
                    }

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

                        // Reseting the state of the variables so that no problems arise when making a new circle
                        drawingCircle = false;
                        pendingCentre = null;
                        previewRadius = null;
                        redraw();
                    }
                }

                break;
            case "Rectangle":
                if (mouseEventType.equals(MouseEvent.MOUSE_PRESSED)) {
                    pendingCorner = new Point(mouseEvent.getX(), mouseEvent.getY());
                    currentMousePoint = null; // clear preview
                    System.out.println("Started Rectangle");
                }
                else if (mouseEventType.equals(MouseEvent.MOUSE_DRAGGED)) {
                    currentMousePoint = new Point(mouseEvent.getX(),mouseEvent.getY());
                    this.redraw();

                }
                else if (mouseEventType.equals(MouseEvent.MOUSE_RELEASED)) {
                    if (pendingCorner != null) {
                        double x1 = pendingCorner.x;
                        double y1 = pendingCorner.y;
                        double x2 = mouseEvent.getX();
                        double y2 = mouseEvent.getY();

                        double width = Math.abs(x2 - x1);
                        double height = Math.abs(y2 - y1);
                        double topLeftX = Math.min(x1, x2);
                        double topLeftY = Math.min(y1, y2);

                        Rectangle r = new Rectangle(new Point(topLeftX, topLeftY), width, height);
                        this.model.addRectangle(r);

                        pendingCorner = null;
                    }
                    // Clear preview state
                    pendingCorner = null;
                    currentMousePoint = null;
                    this.redraw();
                }
                break;
            case "Square": break;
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
            case "Polyline": break;
            default: break;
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
        }

        // Draw live preview for the circle while dragging
        // Mahin Mia
        if (drawingCircle && pendingCentre != null && previewRadius != null) {
            g2d.setStroke(Color.GRAY);
            g2d.setLineDashes(6);
            g2d.strokeOval(pendingCentre.x - previewRadius, pendingCentre.y - previewRadius,
                    2 * previewRadius, 2 * previewRadius);
            g2d.setLineDashes(null);
        }

        //@Author Kira Sandhu
        // Draw Rectangles
        ArrayList<Rectangle> rectangles = this.model.getRectangles();
        g2d.setFill(Color.BLUE);
        for (Rectangle rect : rectangles) {
            double x = rect.getTopLeft().x;
            double y = rect.getTopLeft().y;
            double width = rect.getWidth();
            double height = rect.getHeight();
            g2d.fillRect(x, y, width, height);
        }


        // Draw the current rectangle preview when dragging
        if (pendingCorner != null && currentMousePoint != null) {
            double x1 = pendingCorner.x;
            double y1 = pendingCorner.y;
            double x2 = currentMousePoint.x;
            double y2 = currentMousePoint.y;

            double width = Math.abs(x2 - x1);
            double height = Math.abs(y2 - y1);
            double topLeftX = Math.min(x1, x2);
            double topLeftY = Math.min(y1, y2);

            g2d.setStroke(Color.BLUE);
            g2d.strokeRect(topLeftX, topLeftY, width, height);
        }
        /** @Author Kira Sandhu
        * these next two implementations for squiggle case must be
        * last things in redraw in ordeer to draw ontop of any shape
        * Draw all completed squiggles
         */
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