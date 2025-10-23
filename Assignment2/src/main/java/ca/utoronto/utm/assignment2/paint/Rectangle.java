package ca.utoronto.utm.assignment2.paint;

public class Rectangle {
    private Point topLeft;
    private double width;
    private double height;

    public Rectangle(Point topLeft, double width, double height) {
        this.topLeft = topLeft; // Create rectangle from top left
        this.width = width;
        this.height = height;
    }
    // set and get methods for each instance
    public Point getTopLeft() {return topLeft;}

    public void setTopLeft(Point topLeft) {this.topLeft = topLeft;}

    public double getWidth() {return width;}

    public void setWidth(double width) {this.width = width;}

    public double getHeight() {return height;}

    public void setHeight(double height) {this.height = height;}
}
