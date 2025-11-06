package ca.utoronto.utm.assignment2.paint;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.GridPane;
public class ThicknessChooserPanel extends GridPane {
    private final View view;

    public ThicknessChooserPanel(View view) {
        this.view = view;

        setHgap(8);
        setVgap(6);
        setPadding(new Insets(6, 8, 6, 8));

        // Label
        Label label = new Label("Line Thickness:");

        Slider slider = new Slider(0, 10, 0);
        slider.setShowTickMarks(true);
        slider.setShowTickLabels(true);
        slider.setMajorTickUnit(1);
        slider.setBlockIncrement(1);
        slider.setSnapToTicks(true);

        slider.valueProperty().addListener((obs, oldVal, newVal) -> {
            view.setSelectedThickness(newVal.doubleValue());
        });

        add(label, 0, 0);
        add(slider, 0, 1);
    }
}