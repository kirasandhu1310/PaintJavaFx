package ca.utoronto.utm.assignment2.paint;

import java.util.ArrayList;
import java.util.Observable;

public class PaintModel extends Observable {
    private ArrayList<Point> points = new ArrayList<Point>();
    private ArrayList<Circle> circles = new ArrayList<Circle>();
    private ArrayList<Rectangle> rectangles = new ArrayList<>();
    private ArrayList<ArrayList<Point>> squiggles = new ArrayList<>();
    private ArrayList<Point> currentSquiggle = null;

    public void addPoint(Point p){
        this.points.add(p);
        this.setChanged();
        this.notifyObservers();
    }
    public ArrayList<Point> getPoints(){
        return points;
    }

    public void addCircle(Circle c){
        this.circles.add(c);
        this.setChanged();
        this.notifyObservers();
    }
    public ArrayList<Circle> getCircles(){
        return circles;
    }

    // Call when mouse is pressed
    public void startSquiggle(){
        currentSquiggle = new ArrayList<>();
        squiggles.add(currentSquiggle);
        this.setChanged();
        this.notifyObservers();
    }
    // when mouse is dragged
    public void addPointToCurrent(Point p){
        if(currentSquiggle != null){
            currentSquiggle.add(p);
            this.setChanged();
            this.notifyObservers();
        }
    }

    public void addRectangle(Rectangle rectangle){
        this.rectangles.add(rectangle);
        this.setChanged();
        this.notifyObservers();
    }
    public ArrayList<Rectangle> getRectangles(){
        return this.rectangles;
    }

    // when mouse is released
    public void endCurrentSquiggle(){
        currentSquiggle = null;
        this.setChanged();
        this.notifyObservers();
    }
    // get method squiggle
    public ArrayList<ArrayList<Point>> getSquiggles() {
        return squiggles;
    }
    // get method currentSquiggle
    public ArrayList<Point> getCurrentSquiggle() {
        return currentSquiggle;
    }

    public void addRectangle(Rectangle rectangle){
        this.rectangles.add(rectangle);
        this.setChanged();
        this.notifyObservers();
     }
     public ArrayList<Rectangle> getRectangles(){
        return this.rectangles;
     }

}