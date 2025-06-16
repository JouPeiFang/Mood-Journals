package org.example.petadoptionapp.Test;

import org.example.petadoptionapp.Animal.Animal;
import org.example.petadoptionapp.PetController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class Size {

    @Test
    public void testSize(){

        for(Animal pet : PetController.adoptAnimal){
            assertNotEquals("XL", pet.getSize());

        }
    }



}
