import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentRollMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> studentMap = new HashMap<>();

        // Sample entries
        studentMap.put(101, "Arun Kumar");
        studentMap.put(102, "Priya S");
        studentMap.put(103, "Bharathraj B V");

        System.out.print("How many more students do you want to add? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter Roll Number: ");
            int rollNo = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine().trim();
            studentMap.put(rollNo, name);
        }

        System.out.println("\n=== Student Records (Roll No -> Name) ===");
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("Roll No: " + entry.getKey() + " -> Name: " + entry.getValue());
        }

        System.out.print("\nEnter a Roll Number to search: ");
        int searchRoll = sc.nextInt();
        if (studentMap.containsKey(searchRoll)) {
            System.out.println("Found: " + studentMap.get(searchRoll));
        } else {
            System.out.println("Roll Number " + searchRoll + " not found.");
        }

        sc.close();
    }
}
