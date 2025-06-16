package org.example.petadoptionapp.Animal;

public class Cat extends Animal {

    public Cat(String name, int age, char gender, String location, char size, boolean impfung) {
        super(name, age, gender, location, size, impfung); //It calls the constructor of the Animal class.
    }


    @Override
    public String petName() {
        return "Name: " + getName();
    }

    @Override
    public String petAge() {
        return "Age: " + getAge();
    }

    @Override
    public String petGender(){
        return "Gender: " + getGender();
    }

    @Override
    public String petLocation() {
        return "Location: " + getLocation();
    }

    @Override
    public String petSize() {
        return "Size: " + getSize();
    }

    @Override
    public String isImpfung() {
        return getImpfung() ? "Impfung: Yes" : "Impfung: No";
    }



}