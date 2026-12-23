import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SortNumbersDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("Enter how many numbers you want to sort: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        System.out.println("\nOriginal List   : " + numbers);

        Collections.sort(numbers);
        System.out.println("Ascending Order : " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Descending Order: " + numbers);

        sc.close();
    }
}
