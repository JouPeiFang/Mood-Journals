package org.example.petadoptionapp.Animal;

public class Rabbit extends Animal{
    public Rabbit(String name, int age, char gender, String location, char size, boolean impfung) {
        super(name, age, gender, location, size, impfung);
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
