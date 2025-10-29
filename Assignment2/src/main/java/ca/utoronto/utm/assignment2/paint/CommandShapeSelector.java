package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;

/**
 * Command object responsible for handling shape selection events.
 * Resets all buttons, highlights the selected button, and then updates the active mode in the View.
 *
 * @author Mahin Mia
 */
public class CommandShapeSelector implements EventHandler<ActionEvent> {
    private final View view;
    private final Pane toolbar;

    public CommandShapeSelector(Pane toolbar, View view) {
        this.toolbar = toolbar;
        this.view = view;
    }

    // Mahin Mia
    @Override
    public void handle(ActionEvent event) {
        // Reset all shape buttons visually meaning make sure they are no longer highlighted
        toolbar.getChildren().forEach(node -> node.setStyle(""));

        // Identify the clicked button and get its label
        if (event.getSource() instanceof Button clicked) {
            clicked.setStyle("-fx-background-color: #88BDF2;");
            String selectedShape = clicked.getText();

            // Update the active tool in the View
            view.setMode(selectedShape);

            // Console feedback for debugging
            System.out.println("Selected shape: " + selectedShape);
        }
    }
}
