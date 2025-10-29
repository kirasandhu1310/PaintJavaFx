package ca.utoronto.utm.assignment2.paint;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.Observable;
import java.util.Observer;

public class PaintPanel extends Canvas implements javafx.event.EventHandler<MouseEvent>, Observer {
    private String mode = "";
    private final PaintModel model;
    private final FactoryOfShapes factory;

    // The in-progress shape while dragging
    private Shape current = null;

    public PaintPanel(PaintModel model) {
        super(300, 300);
        this.model = model;
        this.model.addObserver(this);
        this.factory = new FactoryOfShapes(this.model);

        this.addEventHandler(MouseEvent.MOUSE_PRESSED, this);
        this.addEventHandler(MouseEvent.MOUSE_DRAGGED, this);
        this.addEventHandler(MouseEvent.MOUSE_RELEASED, this);

        redraw();
    }

    public void setMode(String mode) { this.mode = mode; }

    @Override
    public void handle(MouseEvent mouseE) {
        if (MouseEvent.MOUSE_PRESSED.equals(mouseE.getEventType())) {
            // Create a fresh shape based on current mode
            current = factory.createShape(mode, mouseE);
            // For modes (current or future) that don't produce a shape (null) do nothing
            if (current != null) {
                // Let update handle initial position if needed
            }
            redraw();
            return;
        }

        if (current != null && MouseEvent.MOUSE_DRAGGED.equals(mouseE.getEventType())) {
            current.updateCanvas(mouseE);
            redraw();
            return;
        }

        if (current != null && MouseEvent.MOUSE_RELEASED.equals(mouseE.getEventType())) {
            current.updateCanvas(mouseE); // shape will self-add to model on when mouse is released
            current = null;
            redraw();
        }
    }

    private void redraw() {
        GraphicsContext g = this.getGraphicsContext2D();
        // Clear canvas
        g.setFill(Color.WHITE);
        g.fillRect(0, 0, this.getWidth(), this.getHeight());

        // Draw finalized shapes
        for (Shape d : this.model.getShapes()) {
            d.drawShapes(g);
        }

        // Draw current preview on top (if there is a preview)
        if (current != null) {
            current.drawShapes(g);
        }
    }

    @Override
    public void update(Observable o, Object arg) {
        redraw();
    }
}
