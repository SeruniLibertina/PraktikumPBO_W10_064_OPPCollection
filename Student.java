public class Student implements Comparable<Student> {
    // Attributes (private for Encapsulation)
    private int studentID;
    private String name;
    private Object department; // Can be Integer or String
    private String address;

    // Constructor
    public Student(int studentID, String name, Object department, String address) {
        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.address = address;
    }

    // Getter methods (Public access to private data)
    public int getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public Object getDepartment() {
        return department;
    }

    public String getAddress() {
        return address;
    }

    // Setter methods (Optional, but good for completeness)
    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(Object department) {
        this.department = department;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Override toString() for easy display
    @Override
    public String toString() {
        return "ID: " + studentID + ", Name: " + name + ", Dept: " + department + ", Address: " + address;
    }

    // Implementation of Comparable for sorting by name (lexicographically)
    // This is required for Collections.sort()
    @Override
    public int compareTo(Student otherStudent) {
        return this.name.compareTo(otherStudent.name);
    }
}