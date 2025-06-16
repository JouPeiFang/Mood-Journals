package org.example.petadoptionapp.Animal;

import javax.lang.model.element.NestingKind;
import java.util.Objects;

public abstract class Animal implements Comparable <Animal> {
    private String name;
    private int age;
    private char gender;
    private String location;
    private char size;
    private boolean impfung;



    public Animal(String name, int age, char gender, String location, char size, boolean impfung){
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.location = location;
        this.size = size;
        this.impfung = impfung;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public char getGender(){
        return gender;
    }

    public String getLocation() {
        return location;
    }

    public char getSize() {
        return size;
    }

    public boolean getImpfung() {
        return impfung;
    }

    @Override
    public int compareTo( Animal other){
        return this.name.compareTo(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return Objects.equals(name, animal.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }



    public abstract String petName();
    public abstract String petAge();
    public abstract String petGender();
    public abstract String petLocation();
    public abstract String petSize();
    public abstract String isImpfung();
}
