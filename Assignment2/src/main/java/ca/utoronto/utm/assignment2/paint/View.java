package ca.utoronto.utm.assignment2.paint;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class View implements EventHandler<ActionEvent> {

        private PaintModel paintModel;
        private PaintPanel paintPanel;
        private ShapeChooserPanel shapeChooserPanel;
        private ThicknessChooserPanel  thicknessPanel;
        private FillStyleChooserPanel fillStylePanel;

        public View(PaintModel model, Stage stage) {
            this.paintModel = model;

            this.paintPanel = new PaintPanel(this.paintModel);
            this.shapeChooserPanel = new ShapeChooserPanel(this);
            this.thicknessPanel = new ThicknessChooserPanel(this);
            this.fillStylePanel = new FillStyleChooserPanel(this);
            // Create color picker and link it to the model
            ColorPicker colorPicker = new ColorPicker(Color.BLACK);
            colorPicker.setOnAction(e ->
                    this.paintModel.setCurrentColor(colorPicker.getValue()));
            BorderPane root = new BorderPane();
            root.setTop(createMenuBar());
            root.setCenter(this.paintPanel);
            root.setLeft(this.shapeChooserPanel);
            root.setRight(this.thicknessPanel);

            root.setBottom(this.fillStylePanel);
            // Combine menu bar and color picker vertically
            VBox topBar = new VBox();
            topBar.getChildren().addAll(createMenuBar(), colorPicker);
            root.setTop(topBar);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Paint");
            stage.show();
        }

        public PaintModel getPaintModel() {
                return this.paintModel;
        }

        // ugly way to do this?
        public void setMode(String mode){
            this.paintPanel.setMode(mode);
        }
        private MenuBar createMenuBar() {

                MenuBar menuBar = new MenuBar();
                Menu menu;
                MenuItem menuItem;

                // A menu for File

                menu = new Menu("File");

                menuItem = new MenuItem("New");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Open");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Save");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menu.getItems().add(new SeparatorMenuItem());

                menuItem = new MenuItem("Exit");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuBar.getMenus().add(menu);

                // Another menu for Edit

                menu = new Menu("Edit");

                menuItem = new MenuItem("Cut");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Copy");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Paste");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menu.getItems().add(new SeparatorMenuItem());
                menuItem = new MenuItem("Undo");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuItem = new MenuItem("Redo");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menu.getItems().add(new SeparatorMenuItem());
                menuItem = new MenuItem("Wipe Board");
                menuItem.setOnAction(this);
                menu.getItems().add(menuItem);

                menuBar.getMenus().add(menu);

                return menuBar;
        }
        public void setSelectedThickness(double thickness) {
            this.paintModel.setCurrentThickness(thickness);
        }
        public void setFillStyle(boolean filled) {
        this.paintModel.setFilled(filled);
        }

        @Override
        public void handle(ActionEvent event) {
                System.out.println(((MenuItem) event.getSource()).getText());
                String command = ((MenuItem) event.getSource()).getText();
                System.out.println(command);

                if (command.equals("Wipe Board")) {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Confirm");
                    alert.setHeaderText(null);
                    alert.setContentText("Clear all shapes?");
                    alert.getButtonTypes().setAll(ButtonType.OK, ButtonType.CANCEL);
                    ButtonType result = alert.showAndWait().orElse(ButtonType.CANCEL);
                    if (result == ButtonType.OK) {
                        this.paintModel.clearAll();
                    }
                    return;
                }


            if (command.equals("Exit")) {
                        Platform.exit();
                }
            if (command.equals("Undo")){
                paintModel.undo();
                return;
            }
            if (command.equals("Redo")){
                paintModel.redo();
                return;
            }
        }

}
