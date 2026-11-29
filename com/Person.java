package com.school.system; // Package declaration

// Superclass
public class Person {

    // Attributes to store person's basic information
    public String name;
    public int age;

// Constructor to initialize name and age
    public Person(String name, int age) {
        this.name = name; // assign name
        this.age = age; // assign age
    }

// Method to display person's details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

