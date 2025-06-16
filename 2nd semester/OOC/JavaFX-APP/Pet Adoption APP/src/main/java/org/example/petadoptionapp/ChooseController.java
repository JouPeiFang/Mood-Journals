package org.example.petadoptionapp;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.petadoptionapp.Animal.Animal;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ChooseController {

    @FXML
    private Label messageLabel;

    private List<Animal> selectedAnimals;

    public void setSelectedAnimals(List<Animal> animals) {
        this.selectedAnimals = animals;
        displayMessage(); //in case user wants to change the animal, UI needs to update accordingly to show the new information.
    }


    public void displayMessage(){
        StringBuilder display = new StringBuilder();
        for(Animal animal: selectedAnimals){
            display.append("Thank you for choosing ").append(animal.getName()).append(" \n   Please take care of me! 😍\n");
        }

        messageLabel.setText(display.toString());

    }

    @FXML
    private void handleDownloadCertificate() {
        if (selectedAnimals == null || selectedAnimals.isEmpty()) {
            System.out.println("No animals selected.");
            return;
        }

        StringBuilder content = new StringBuilder();
        content.append("-----------------------------\n");
        content.append("  Pet Adoption Certificate\n");
        content.append("-----------------------------\n");
        for (Animal animal : selectedAnimals) {
            content.append("Adopted Pet: ").append(animal.getName()).append("\n");
        }

        content.append("Date: ").append(java.time.LocalDate.now()).append("\n");
        content.append("Thank you for adopting!\n");

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Certificate");
        fileChooser.setInitialFileName("certificate.txt");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showSaveDialog(new Stage());
        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(content.toString());
                System.out.println("Certificate saved at: " + file.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }




}
