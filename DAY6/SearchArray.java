package DAY6;
import java.util.Scanner;

public class SearchArray {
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

        // Search after input is done
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (arr[i] == a) {
                System.out.println("The index is: " + i);
                found = true;
                break; // remove break if you want all occurrences
            }
        }

        if (!found) {
            System.out.println("Number is not found");
        }

        sc.close();
    }
}
