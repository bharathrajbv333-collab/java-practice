import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String toFileString() {
        return id + "," + name + "," + department + "," + salary;
    }

    public static Employee fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            return null;
        }
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        String department = parts[2].trim();
        double salary = Double.parseDouble(parts[3].trim());
        return new Employee(id, name, department, salary);
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-20s | Dept: %-12s | Salary: Rs. %.2f",
                id, name, department, salary);
    }
}

public class EmployeeManagementSystem {
    private static final String FILE_NAME = "employees.txt";
    private static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        int choice = 0;
        do {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Sort Employees by Salary (High to Low)");
            System.out.println("5. Save & Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addEmployee(sc);
                        break;
                    case 2:
                        displayEmployees();
                        break;
                    case 3:
                        searchEmployee(sc);
                        break;
                    case 4:
                        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
                        System.out.println("Employees sorted by salary (high to low).");
                        displayEmployees();
                        break;
                    case 5:
                        saveToFile();
                        System.out.println("Data saved to " + FILE_NAME + ". Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number from 1 to 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numeric values where required.");
                sc.nextLine(); // clear invalid buffer
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);

        sc.close();
    }

    private static void addEmployee(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                throw new IllegalArgumentException("Employee with ID " + id + " already exists.");
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        System.out.print("Enter Department: ");
        String dept = sc.nextLine().trim();
        if (dept.isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }

        employees.add(new Employee(id, name, dept, salary));
        saveToFile();
        System.out.println("Employee added and saved successfully.");
    }

    private static void displayEmployees() {
        System.out.println("\n--- Employee Records ---");
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        System.out.println("------------------------");
    }

    private static void searchEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to search: ");
        int id = sc.nextInt();
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                System.out.println("Employee Found: " + emp);
                return;
            }
        }
        System.out.println("Employee with ID " + id + " not found.");
    }

    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Employee emp : employees) {
                writer.write(emp.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving data to file: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Employee emp = Employee.fromFileString(line);
                    if (emp != null) {
                        employees.add(emp);
                    }
                }
            }
            System.out.println("Loaded " + employees.size() + " employee record(s) from " + FILE_NAME);
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading data from file: " + e.getMessage());
        }
    }
}
