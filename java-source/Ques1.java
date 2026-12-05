import java.util.Scanner;

// Superclass Person
class Person {
    // Private attributes
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Subclass Student
class Student extends Person {
    private String course; // additional attribute

    // Constructor
    public Student(String name, int age, String course) {
        super(name, age); // call superclass constructor
        this.course = course;
    }

    // Polymorphism(Method overriding)
    public void displayInfo() {
        super.displayInfo(); // call parent method
        System.out.println("Course: " + course);
    }
}

// Subclass Lecturer
class Lecturer extends Person {
    private String department; // additional attribute

    // Constructor
    public Lecturer(String name, int age, String department) {
        super(name, age);
        this.department = department;
    }

    // Polymorphism(Method overriding)
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
    }
}

public class Ques1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create at least one object of each subclass
        Student s = new Student("Hilary", 20, "OOP");
        Lecturer l = new Lecturer("En.Ahmad", 45, "JTMK");

        // Display information
        System.out.println("STUDENT INFORMATION:");
        s.displayInfo();

        System.out.println("\nLECTURER INFORMATION:");
        l.displayInfo();

        // Prompt user to enter a sentence
        System.out.println("\nEnter a sentence: ");
        String sentence = sc.nextLine();

        // Count number of characters
        int length = sentence.length();

        // Extract part of the sentence (first 5 characters)
        String part = sentence.substring(0, 5);

        // Display results
        System.out.println("\nSENTENCE INFORMATION:");
        System.out.println("Total number of characters: " + length);
        System.out.println("Extract certain part of the sentence: " + part);

    }
}
