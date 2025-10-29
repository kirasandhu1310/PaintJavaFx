package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.layout.GridPane;
import java.util.Objects;

public class ShapeChooserPanel extends GridPane {
    private final View view;
    private final EventHandler<ActionEvent> command;

    public ShapeChooserPanel(View view) {
        this.view = Objects.requireNonNull(view, "view must not be null");
        this.command = new CommandShapeSelector(this, view);

        // Polishing the layout
        setHgap(8);
        setVgap(6);
        setPadding(new Insets(6, 8, 6, 8));

        // Place buttons in two columns for a compact and good-looking toolbar
        final int columns = 2;
        for (int i = 0; i < Shape.shapes.length; i++) {
            String shapeType = Shape.shapes[i];
            int row = i / columns;
            int col = i % columns;
            add(createSelector(shapeType), col, row);
        }
    }

    private ModeShapeSelector createSelector(String shapeType) {
        ModeShapeSelector selector = new ModeShapeSelector(shapeType, command);
        // Make buttons expand to fill column width
        GridPane.setFillWidth(selector, true);
        selector.setMaxWidth(Double.MAX_VALUE);
        return selector;
    }
}
