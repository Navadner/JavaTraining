package DAY6;
import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter the number to search: ");
        int a = sc.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Count frequency
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == a) {
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Frequency of " + a + " is: " + count);
        } else {
            System.out.println("Number not found");
        }

        sc.close();
    }
}
