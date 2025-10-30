package ca.utoronto.utm.assignment2.paint;

import javafx.scene.input.MouseEvent;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Square extends Rectangle{
    public Square(Point firstCorner, Point secondCorner, PaintModel model) {
        super(firstCorner, secondCorner, model);
    }
    /**
     * Overriding setSecondCorner so that the width is equal to the length
     */
    @Override
    public void setSecondCorner(Point secondCorner) {
        double difX = secondCorner.x - getFirstCorner().x;
        double difY = secondCorner.y - getFirstCorner().y;

        double minSide  = Math.min(Math.abs(difX),Math.abs(difY));

        double x = getFirstCorner().x + Math.copySign(minSide, difX);
        double y = getFirstCorner().y + Math.copySign(minSide, difY);
        super.setSecondCorner(new Point(x, y));

    }
    @Override
    public void drawShapes(GraphicsContext g2d) {
        g2d.setFill(Color.BLACK);
        g2d.fillRect(getTopLeft().x, getTopLeft().y, getWidth(), getHeight());
    }
    public void updateCanvas(MouseEvent mouseE) {
        Point point = new Point(mouseE.getX(), mouseE.getY());
        this.setSecondCorner(point);

        if (MouseEvent.MOUSE_RELEASED.equals(mouseE.getEventType())) {
            this.setSecondCorner(point);
            this.canvasModel.addShape(this); // self-add to model keeping the program modularity
        }
    }
}