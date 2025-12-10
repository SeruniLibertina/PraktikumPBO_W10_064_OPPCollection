import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

public class MainTask {
    public static void main(String[] args) {
        System.out.println("--- First Task Implementation ---");

        // ----------------------------------------------------
        // Part A: Create 5 student objects, add to ArrayList, and sort by name
        // ----------------------------------------------------
        System.out.println("\n[A] ArrayList & Sorting by Name:");

        // Create an ArrayList to store Student objects [cite: 8, 213]
        ArrayList<Student> studentList = new ArrayList<>();

        // Create 5 student objects
        Student s1 = new Student(101, "Budi", "Informatika", "Jl. Mawar 1");
        Student s2 = new Student(105, "Andi", 15, "Jl. Anggrek 5");
        Student s3 = new Student(103, "Cintia", "Akuntansi", "Jl. Melati 3");
        Student s4 = new Student(102, "Dian", "Computer Science", "Jl. Kenanga 2");
        Student s5 = new Student(104, "Eko", 20, "Jl. Dahlia 4");

        // Add to ArrayList
        studentList.add(s1);
        studentList.add(s2);
        studentList.add(s3);
        studentList.add(s4);
        studentList.add(s5);

        System.out.println("Before Sorting:");
        for (Student s : studentList) {
            System.out.println(s);
        }
        
        // Sort the ArrayList by name using Collections.sort() [cite: 237]
        // Requires Student class to implement Comparable<Student>
        Collections.sort(studentList);

        System.out.println("\nAfter Sorting by Name (A-Z):");
        for (Student s : studentList) {
            System.out.println(s);
        }

        // ----------------------------------------------------
        // Part B: Create 5 student objects, add to Vector, and display Computer Science students
        // ----------------------------------------------------
        System.out.println("\n" + "-".repeat(30));
        System.out.println("[B] Vector & Filtering by Department:");

        // Create a Vector (similar to ArrayList but synchronized, older)
        Vector<Student> studentVector = new Vector<>();

        // Create 5 *new* student objects for the Vector as per instruction
        Student v1 = new Student(201, "Fajar", "Computer Science", "Jakarta");
        Student v2 = new Student(202, "Gita", "Sistem Informasi", "Bandung");
        Student v3 = new Student(203, "Hadi", "Computer Science", "Surabaya");
        Student v4 = new Student(204, "Intan", "Teknik Elektro", "Medan");
        Student v5 = new Student(205, "Joko", 12, "Yogyakarta");

        // Add to Vector
        studentVector.add(v1);
        studentVector.add(v2);
        studentVector.add(v3);
        studentVector.add(v4);
        studentVector.add(v5);

        System.out.println("Students in 'Computer Science' department:");
        
        // Iterate and display students in 'Computer Science' department
        for (Student s : studentVector) {
            // Check if the department is a String and equals "Computer Science" (case-insensitive)
            if (s.getDepartment() instanceof String && 
                ((String) s.getDepartment()).equalsIgnoreCase("Computer Science")) {
                System.out.println(s);
            }
        }
    }
}