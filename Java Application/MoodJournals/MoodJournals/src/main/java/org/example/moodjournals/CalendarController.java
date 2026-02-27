package org.example.moodjournals;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class CalendarController {
    @FXML
    public void BacktoHomePage(ActionEvent event){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    @FXML
    private FlowPane calendar;

    @FXML
    public void initialize() {
        int rows = 5;
        int columns = 7;

        int[] days = new int[31]; // number
        for (int i = 0; i < 31; i++) {
            days[i] = i + 1;
        }

        int dayIndex = 0;

        // boxes
        for (int i = 0; i < columns * rows; i++) {
            StackPane box = new StackPane();

            box.setPrefSize(100, 100);
            box.setStyle("-fx-border-color:#528B40; -fx-background-color: #FAF8F3;");

            if (dayIndex < days.length) {
                Label dateLabel = new Label(String.valueOf(days[dayIndex]));
                StackPane.setAlignment(dateLabel, javafx.geometry.Pos.TOP_LEFT);
                dateLabel.setStyle("-fx-font-weight: bold; -fx-padding: 8px; -fx-text-fill: #5C3E18;");
                dayIndex++;

                ComboBox<String> comboBox = new ComboBox<>();
                comboBox.getItems().addAll("Option1", "Option2", "Option3", "Option4", "Option5");
                comboBox.setPrefWidth(80);
                configureComboBox(comboBox);

                box.getChildren().addAll(dateLabel, comboBox); //add number and combobox into calendar box
            }

            calendar.getChildren().add(box);
        }
    }

    // add pictures as my options
    private void configureComboBox(ComboBox<String> comboBox) {
        comboBox.setCellFactory(param -> new ListCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String item, boolean empty) { //how the items in the dropdown are displayed
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    Image image = getImageForOption(item);
                    imageView.setImage(image);
                    imageView.setFitWidth(32);
                    imageView.setFitHeight(32);
                    setGraphic(imageView);
                }
            }
        });

        comboBox.setButtonCell(new ListCell<>() {
            private final ImageView imageView = new ImageView();

            @Override
            protected void updateItem(String item, boolean empty) { //how the selected item in the ComboBox button is displayed
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    Image image = getImageForOption(item);
                    imageView.setImage(image);
                    imageView.setFitWidth(32);
                    imageView.setFitHeight(32);
                    setGraphic(imageView);
                }
            }
        });
    }

    private Image getImageForOption(String option) {
        switch (option) {
            case "Option1":
                return new Image(getClass().getResource("/Pictures/PickHeart.PNG").toExternalForm());
            case "Option2":
                return new Image(getClass().getResource("/Pictures/YellowHeart.PNG").toExternalForm());
            case "Option3":
                return new Image(getClass().getResource("/Pictures/GreenHeart.PNG").toExternalForm());
            case "Option4":
                return new Image(getClass().getResource("/Pictures/BlueHeart.PNG").toExternalForm());
            case "Option5":
                return new Image(getClass().getResource("/Pictures/PurpleHeart.PNG").toExternalForm());
            default:
                return new Image(getClass().getResource("/Pictures/ChristmasTree2.PNG").toExternalForm());
        }
    }
}
