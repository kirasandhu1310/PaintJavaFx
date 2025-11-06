package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class Rectangle extends Shape { // Used Kira's Implementation here
    // Private -> Protected, it's child needs it - Allan
    protected Point topLeft;
    protected double width;
    protected double height;

    // Corner-based helpers for Square and anchor
    protected Point firstCorner; // anchor on press
    protected Point secondCorner; // shows live on drag and final on release of mouse

    public Rectangle(Point firstCorner, Point secondCorner, PaintModel model, Color color) {
        super(model, color);
        this.firstCorner = firstCorner;
        this.secondCorner = secondCorner;
        recomputeBoxFromCorners();
    }

    public Point getTopLeft() {
        return this.topLeft;
    }
    public double getWidth() {
        return this.width;
    }
    public double getHeight() {
        return this.height;
    }
    public Point getFirstCorner() {
        return this.firstCorner;
    }
    public Point getSecondCorner() {
        return this.secondCorner;
    }

    public void setTopLeft(Point topLeft) {
        // Move the box such that top-left changes, keep current width/height
        this.topLeft = topLeft;
        // Update corners to stay coherent with the box
        this.firstCorner = new Point(topLeft.x, topLeft.y);
        this.secondCorner = new Point(topLeft.x + width, topLeft.y + height);
    }
    public void setWidth(double width) {
        this.width = width;
        this.secondCorner = new Point(this.topLeft.x + width, this.topLeft.y + this.height);
    }
    public void setHeight(double height) {
        this.height = height;
        this.secondCorner = new Point(this.topLeft.x + this.width, this.topLeft.y + height);
    }

    /**
     * Set the second corner then calculate again
     * Square will override this to make sure all the sides are equal
     */
    public void setSecondCorner(Point secondCorner) {
        this.secondCorner = secondCorner;
        recomputeBoxFromCorners();
    }

    private void recomputeBoxFromCorners() {
        double x1 = firstCorner.x;
        double y1 = firstCorner.y;
        double x2 = secondCorner.x;
        double y2 = secondCorner.y;

        double width = Math.abs(x2 - x1);
        double height = Math.abs(y2 - y1);
        double topLeftX = Math.min(x1, x2);
        double topLeftY = Math.min(y1, y2);

        this.topLeft = new Point(topLeftX, topLeftY);
        this.width = width;
        this.height = height;
    }

    // Shape (Strategy)
    @Override
    public void updateCanvas(MouseEvent mouseE) {
        // Update preview the rectangle while dragging and then will finalize itself on release
        Point point = new Point(mouseE.getX(), mouseE.getY());
        this.setSecondCorner(point);

        if (MouseEvent.MOUSE_RELEASED.equals(mouseE.getEventType())) {
            this.setSecondCorner(point);
            this.canvasModel.addDrawables(this); // self-add to model keeping the program modularity
        }
    }

    @Override
    public void draw(GraphicsContext g2d) {

        applyStyle(g2d);
        g2d.fillRect(this.topLeft.x, this.topLeft.y, this.width, this.height);
        g2d.strokeRect(this.topLeft.x, this.topLeft.y, this.width, this.height);
    }
}


