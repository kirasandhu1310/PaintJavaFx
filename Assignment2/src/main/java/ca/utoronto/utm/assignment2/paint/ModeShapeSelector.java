package ca.utoronto.utm.assignment2.paint;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/** Used Allan's previous implementation to set the image for the buttons
 *
 * @author Mahin Mia
 */
public class ModeShapeSelector extends Button {
    public ModeShapeSelector(String imageLabel, EventHandler<ActionEvent> command) {
        super(imageLabel);
        this.setFocusTraversable(false); // javafx autofocuses first button, outlining it, this removes it
        // Used Allans implementation here
        Image icon = new Image(getClass().getResource("/icons/" + imageLabel + ".png").toExternalForm());
        // It takes the image taken from the path and converts it to a node
        ImageView node_icon = new ImageView(icon);

        // These two must be the same otherwise the image will look squished
        // Important cause then a circle might look like an oval and then user will get confused
        // Or a rectangle might look like a square
        node_icon.setFitWidth(50);
        node_icon.setFitHeight(50);

        this.setGraphic(node_icon);
        this.setContentDisplay(ContentDisplay.GRAPHIC_ONLY); // Makes text invisible so it still works with PaintPanel

        this.setMinWidth(100);
        this.setOnAction(command);

    }
}
