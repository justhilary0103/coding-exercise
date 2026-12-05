import java.util.*; 
 
class Course { 
    // private attributes 
    private String courseCode; 
    private String courseName; 
    private String creditHour; 
 
    // constructor 
    public Course(String courseCode, String courseName, String creditHour) { 
        this.courseCode = courseCode; 
        this.courseName = courseName; 
        this.creditHour = creditHour; 
    } 
 
    // getter & setter method 
    public String getCourseCode() { return courseCode; } 
    public void setCourseCode(String courseCode) {  this.courseCode = courseCode; } 
    public String getCourseName() { return courseName; } 
    public void setCourseName(String courseName) { this.courseName = courseName; } 
    public String getCreditHour() { return creditHour; } 
    public void setCreditHour(String creditHour) { this.creditHour = creditHour; } 
 
    // display the course information 
    public void displayCourse() { 
        System.out.println("Course Code : " + courseCode); 
        System.out.println("Course Name : " + courseName); 
        System.out.println("Credit Hour : " + creditHour); 
    } 
} 
 
public class course_info { 
    // stores total credit hour in integer and returns array 
    public static int total(int[] arr) { 
        int total = 0; 
        for (int i = 0; i < 3; i++) { 
            total += arr[i]; 
        } 
        return total; 
    } 
 
public static void main(String[] args) { 
    // Scanner 
        Scanner sc = new Scanner(System.in); 
        // ArrayList 
        ArrayList<Course> list = new ArrayList<>(); 
        for (int i = 1; i <= 3; i++) { 
            System.out.println("Enter Course " + i + " Details"); 
            System.out.print("Course Code: "); 
            String code = sc.nextLine(); 
            System.out.print("Course Name: "); 
            String name = sc.nextLine(); 
            System.out.print("Credit Hour: "); 
            String hour = sc.nextLine(); 
            list.add(new Course(code, name, hour)); 
            System.out.println(); 
        } 
         
        System.out.println("--- Course Information ---"); 
 
        // one-dimensional array to store the credit hours of all courses 
        int[] arr = new int[3]; 
        int a = 0; 
          
        // loop to display all course details 
        for (int i = 0; i < list.size(); i++) { 
            Course c = list.get(i); 
            c.displayCourse(); 
 
            // type casting: converting a String credit hour value into an integer 
            int ch = Integer.parseInt(c.getCreditHour());  
            arr[i] = ch; 
 
            // selection statement 
            if (ch >= 3) 
                System.out.println("Type: CORE"); 
            else 
                System.out.println("Type: ELECTIVE"); 
 
            System.out.println(); 
        } 
 
        // display total credit hours 
        int total = total(arr); 
        System.out.println("Total Credit Hours: " + total); 
    } 
} 
 
