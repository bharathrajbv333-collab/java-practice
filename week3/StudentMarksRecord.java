import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentMarksRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marksList = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for Student " + (i + 1) + ": ");
            int mark = sc.nextInt();
            while (mark < 0 || mark > 100) {
                System.out.print("Invalid marks (enter 0-100): ");
                mark = sc.nextInt();
            }
            marksList.add(mark);
        }

        if (marksList.isEmpty()) {
            System.out.println("No marks entered.");
        } else {
            int highest = Collections.max(marksList);
            int lowest = Collections.min(marksList);
            int sum = 0;
            for (int m : marksList) {
                sum += m;
            }
            double average = (double) sum / marksList.size();

            System.out.println("\n=== Student Marks Summary ===");
            System.out.println("All Marks    : " + marksList);
            System.out.println("Highest Mark : " + highest);
            System.out.println("Lowest Mark  : " + lowest);
            System.out.printf("Average Mark : %.2f%n", average);
        }

        sc.close();
    }
}
