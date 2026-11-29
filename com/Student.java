package com.school.system; // Package declaration

// Student class inherits from Person class
public class Student extends Person {
    public String id;
    public String course;

// Constructor for Student class
public Student(String id, String name, int age, String course) {

// Call parent class constructor
    super(name, age);

// Initialize student-specific data
    this.id = id;
    this.course = course;
}

// Polymorphism (method overriding)
public void display() {
    System.out.println("ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Course: " + course);
    }
}
