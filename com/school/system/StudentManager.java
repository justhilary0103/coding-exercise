package com.school.system;

import java.util.ArrayList; // Import ArrayList

// Class to manage all student records
public class StudentManager {

// ArrayList to store multiple student objects
    ArrayList<Student> list = new ArrayList<>();

// Method to add student into ArrayList
    public void addStudent(Student s) {
        list.add(s);
}

// Method to display all students
    public void viewStudent() {
        
// Check if list is empty
        if (list.size() == 0) {
            System.out.println("No student found.");
            return;
        }
        // Loop through all students
        for (int i = 0; i < list.size(); i++) {
            list.get(i).display();
            System.out.println("-------------");
        }
    }

// Method to search student by ID
    public void searchStudent(String id) {

       // Loop through student list
        for (int i = 0; i < list.size(); i++) {
             
           // Compare input ID with stored ID
            if (list.get(i).id.equals(id)) {   // IMPORTANT FIX
                System.out.println("Student Found:");
                list.get(i).display();
                return;
            }
        }

        // If no matching student found
        System.out.println("Student not found.");
    }
}
