package com.example.models;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {
    public boolean modified = false;

    private final IntegerProperty id;
    private final StringProperty name;
    private final StringProperty firstname;
    private final StringProperty grade;
    private final IntegerProperty age;
    private final DoubleProperty average;

    public Student(int id, String name, String firstname, int age, String grade, double average ) {
        this.id = new SimpleIntegerProperty(id);
        this.name = new SimpleStringProperty(name);
        this.firstname = new SimpleStringProperty(firstname);
        this.age = new SimpleIntegerProperty(age);
        this.grade = new SimpleStringProperty(grade);
        this.average =new SimpleDoubleProperty(average);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", firstname='" + firstname + '\'' +
                ", age=" + age +
                ", grade='" + grade + '\'' +
                ", average=" + average +
                '}';
    }


    // Getters
    public int getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getFirstname() { return firstname.get(); }
    public int getAge() { return age.get(); }
    public String getGrade() { return grade.get(); }
    public double getAverage() { return average.get(); }

    // Setters
    public void setName(String name) { this.name.set(name); }
    public void setFirstname(String firstname) { this.firstname.set(firstname); }
    public void setAge(int age) { this.age.set(age); }
    public void setGrade(String grade) { this.grade.set(grade); }
    public void setAverage(Double average) { this.average.set(average); }

    // Property methods (utilisés par JavaFX TableView)
    public IntegerProperty idProperty() { return id; }
    public StringProperty nameProperty() { return name; }
    public StringProperty firstnameProperty() { return firstname; }
    public IntegerProperty ageProperty() { return age; }
    public StringProperty gradeProperty() { return grade; }
    public DoubleProperty averageProperty() { return average; }
}
