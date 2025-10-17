package ca.utoronto.utm.assignment2.paint;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;

public class ShapeChooserPanel extends GridPane implements EventHandler<ActionEvent> {

        private final View view;
        private final List<Button> buttons = new ArrayList<>();
        private Button selectedButton = null;

        public ShapeChooserPanel(View view) {

                this.view = view;

                String[] buttonLabels = { "Circle", "Rectangle", "Square", "Squiggle", "Polyline" };

                int row = 0;
                for (String label : buttonLabels) {
                    Button button = new Button(label);
                    button.setMinWidth(100);
                    this.add(button, 0, row);
                    row++;
                    button.setOnAction(this);
                    buttons.add(button);
                }
        }

        @Override
        public void handle(ActionEvent event) {
                //String command = ((Button) event.getSource()).getText();
                //view.setMode(command);
                //System.out.println(command);
                Button clicked = (Button) event.getSource();
                view.setMode(clicked.getText());
                setSelected(clicked);
                System.out.println(clicked.getText());
        }
        /**
         * Highlights the clicked button and makes sure that no other button has a highlight
         * @author Mahin Mia
         */
        private void setSelected(Button b){
            if(b == selectedButton) return;

            // Clear previous highlights
            for (Button btn: buttons){
                // This resets to the default button without highlight
                btn.setStyle("-fx-focus-color: transparent; -fx-faint-focus-color: transparent;");
                btn.setDisable(false);
            }

            // Apply the highlight to the clicked button
            selectedButton = b;
            if(selectedButton != null){
                selectedButton.setStyle("-fx-background-color: -fx-accent; -fx-text-fill: white; -fx-font-weight: bold;");
                selectedButton.setDisable(true);
            }
        }

}


