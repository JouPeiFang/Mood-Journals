package org.example.petadoptionapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.petadoptionapp.Animal.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HelloController {

    public void nextPage(ActionEvent event){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("adopt-page.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
        }catch (IOException e){
            e.printStackTrace();
        }
    }
    }
