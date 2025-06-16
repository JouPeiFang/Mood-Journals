package org.example.petadoptionapp;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.stage.Stage;
import org.example.petadoptionapp.Animal.*;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class PetController {

    @FXML
    private Label Info;


    @FXML
    private RadioButton catButton, dogButton, rabbitButton, dog2Button;


    private final List<Animal> selectedAnimal = new ArrayList<>();


    public final static List<Animal> adoptAnimal = new ArrayList<>(List.of(

            new Cat("Sissy 🐱", 2, 'F',"Frankfurt am Main", 'S', true),
            new Dog("Cookie 🍪", 5, 'M',"Aschaffenburg", 'L',false),
            new Dog2("Pooh 🐶", 1, 'M',"Rüsselsheim", 'M', true),
            new Rabbit("Luna 🐰", 3, 'F',"Mainz", 'S', false)

    ));



    @FXML
    public void initialize(){

        StringBuilder allInfo = new StringBuilder(); //Efficiency in String Concatenation
                                                    //Better Performance for Loops
                                                    //Cleaner Code Structure

        Collections.sort(adoptAnimal); //Compare with alphabet
        for(Animal showInfo: adoptAnimal){
            allInfo.append("\n\n\n\n\n\n").append(showInfo.petName()).append("\n")
                    .append(showInfo.petAge()).append("\n")
                    .append(showInfo.petGender()).append("\n")
                    .append(showInfo.petLocation()).append("\n")
                    .append(showInfo.petSize()).append("\n")
                    .append(showInfo.isImpfung());
        }

        Info.setText(allInfo.toString());


        catButton.setOnAction(event -> updateSelectedPet(adoptAnimal.get(0), catButton));
        dogButton.setOnAction(event -> updateSelectedPet(adoptAnimal.get(1), dogButton));
        rabbitButton.setOnAction(event -> updateSelectedPet(adoptAnimal.get(2), rabbitButton));
        dog2Button.setOnAction(event -> updateSelectedPet(adoptAnimal.get(3), dog2Button));

        ToggleGroup group = new ToggleGroup();  // Make user can only select one
        catButton.setToggleGroup(group);
        dogButton.setToggleGroup(group);
        rabbitButton.setToggleGroup(group);
        dog2Button.setToggleGroup(group);


    }


    public void updateSelectedPet(Animal animal, RadioButton button){ //
        if (button.isSelected()) {
            if (!selectedAnimal.contains(animal)) {
                selectedAnimal.add(animal);
            }
        } else {
            selectedAnimal.remove(animal);
        }
    }

    //It checks if the selectedAnimal list does not already contain the animal.
    //If not, it adds the animal to the list.
    //If the RadioButton is not selected, it removes the animal from the selectedAnimal list



    public void backToFirstPage(ActionEvent event){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("hello-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void lastPage(ActionEvent event){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("choose-page.fxml"));
            Parent root = loader.load();
            ChooseController chooseController = loader.getController();
            chooseController.setSelectedAnimals(selectedAnimal);  //let ChooseController get selectedAnimal to the next page.
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        }catch (IOException e){
            e.printStackTrace();
        }
    }





}
