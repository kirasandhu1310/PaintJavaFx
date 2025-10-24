package ca.utoronto.utm.assignment2.paint;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.image.Image;
import java.util.ArrayList;
import java.util.List;

public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

    private final View view;
    private final List<Button> buttons = new ArrayList<>();
    private Button selectedButton = null;
    // Make new image for icons
    private Image CircleImage = new Image(getClass().getResource("/icons/Circle.png").toExternalForm());
    private Image RectangleImage = new Image(getClass().getResource("/icons/Rectangle.png").toExternalForm());
    private Image PolylineImage = new Image(getClass().getResource("/icons/Polyline.png").toExternalForm());
    private Image SquareImage = new Image(getClass().getResource("/icons/Square.png").toExternalForm());
    private Image SquiggleImage = new Image(getClass().getResource("/icons/Squiggle.png").toExternalForm());

    /**
     * Constructor for the ShapeChooserPanel
     * @param view View
     *
     * @author Allan Chen
     */
    public ShapeChooserPanel(View view) {

        this.view = view;
        String[] buttonLabels = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline" };
        // Create new list of button icons
        Image[] buttonIcons = { CircleImage , RectangleImage, SquareImage, SquiggleImage, PolylineImage };

        int row = 0;
        for (int i = 0; i < buttonLabels.length; i++) {
            ImageView icon = new ImageView(buttonIcons[i]);
            // Create button with both label and icon
            Button button = new Button(buttonLabels[i], icon);
            button.setMinWidth(100);
            button.setContentDisplay(ContentDisplay.GRAPHIC_ONLY); // Makes text invisible so it still works with PaintPanel
            this.add(button, 0, row);
            row++;
            button.setOnAction(this);
            buttons.add(button);
        }
    }

    @Override
    public void handle(ActionEvent event) {
        Button clicked = (Button) event.getSource();
        view.setMode(clicked.getText());
        setSelected(clicked);
        System.out.println(clicked.getText());
    }
    /**
     * Highlights the clicked button and makes sure that no other button has a highlight
     * @param b button
     *
     * @author Mahin Mia
     */
    private void setSelected(Button b){
        if(b == selectedButton) return;

        // Clear previous highlights
        for (Button btn : buttons){
            // This resets to the default button without highlight
            btn.setStyle("-fx-focus-color: transparent; -fx-faint-focus-color: transparent;");
        }

        // Apply the highlight to the clicked button
        selectedButton = b;
        if(selectedButton != null){
            selectedButton.setStyle("-fx-background-color: -fx-accent;");
        }
    }

}
