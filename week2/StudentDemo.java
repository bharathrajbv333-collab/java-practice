class Student {
    // Encapsulation: private attributes
    private int rollNo;
    private String name;
    private String department;
    private double cgpa;

    // Default constructor
    public Student() {
        this.rollNo = 0;
        this.name = "Unknown";
        this.department = "Unassigned";
        this.cgpa = 0.0;
    }

    // Parameterized constructor (Constructor Overloading)
    public Student(int rollNo, String name, String department, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.cgpa = cgpa;
    }

    // Method to display student details
    public void displayInfo() {
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Name       : " + name);
        System.out.println("Department : " + department);
        System.out.println("CGPA       : " + cgpa);
        System.out.println("-------------------------");
    }

    // Getter and Setter for CGPA
    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa >= 0.0 && cgpa <= 10.0) {
            this.cgpa = cgpa;
        } else {
            System.out.println("Invalid CGPA value.");
        }
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        // Creating objects using overloaded constructors
        Student s1 = new Student(101, "Arun Kumar", "CSBS", 8.7);
        Student s2 = new Student(102, "Priya S", "CSE", 9.1);
        Student s3 = new Student(); // Uses default constructor

        System.out.println("=== Student Records ===");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        // Updating CGPA using setter
        s1.setCgpa(8.9);
        System.out.println("Updated CGPA for Arun: " + s1.getCgpa());
    }
}
