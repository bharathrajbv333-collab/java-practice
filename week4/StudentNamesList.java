import java.util.ArrayList;
import java.util.Scanner;

public class StudentNamesList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> studentNames = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name of Student " + (i + 1) + ": ");
            String name = sc.nextLine().trim();
            studentNames.add(name);
        }

        System.out.println("\n=== List of Student Names ===");
        for (int i = 0; i < studentNames.size(); i++) {
            System.out.println((i + 1) + ". " + studentNames.get(i));
        }

        sc.close();
    }
}
