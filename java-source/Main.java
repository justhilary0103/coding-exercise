import java.util.Scanner; // Import Scanner for user input
import com.school.system.*; // Import package classes

public class Main{
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Create StudentManager object
        StudentManager sm = new StudentManager();

        // Infinite loop for menu
        while (true) {
            
            // Display menu
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
    
            // Exception handling for invalid menu input
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter number only!");
                continue;
            }

            // Option 1: Add student
            if (choice == 1) {
                try {
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();   // STRING ID

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                
                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    Student s = new Student(id, name, age, course);
                    sm.addStudent(s);

                    System.out.println("Student added!");

                } catch (NumberFormatException e) {
                    System.out.println("Invalid age input!");
                }

            // Option 2: View students
            } else if (choice == 2) {
                sm.viewStudent();

            // Option 3: Search student
            } else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                String id = sc.nextLine();

                sm.searchStudent(id);
 
            // Option 4: Exit
            } else if (choice == 4) {
                System.out.println("Exit program.");
                break;

            // Invalid choice
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
