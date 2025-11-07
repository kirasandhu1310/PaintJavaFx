package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;

public class FillStyleChooserPanel extends GridPane {
    private final View view;

    public FillStyleChooserPanel(View view) {
        this.view = view;

        setHgap(8);
        setVgap(6);
        setPadding(new Insets(6, 8, 6, 8));

        Label label = new Label("Fill Style:");

        ToggleGroup group = new ToggleGroup();

        RadioButton filledButton = new RadioButton("Filled");
        filledButton.setToggleGroup(group);
        filledButton.setSelected(true); // default

        RadioButton outlineButton = new RadioButton("Outline");
        outlineButton.setToggleGroup(group);

        // When user switches fill style
        group.selectedToggleProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == filledButton) {
                view.setFillStyle(true);
            } else if (newVal == outlineButton) {
                view.setFillStyle(false);
            }
        });

        add(label, 0, 0);
        add(filledButton, 0, 1);
        add(outlineButton, 0, 2);
    }
}