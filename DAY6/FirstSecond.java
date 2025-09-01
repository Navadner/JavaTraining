package DAY6;
import java.util.*;

public class FirstSecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int half = n / 2;  // starting index of second half

        if (n - half < 2) {
            System.out.println("Not enough elements in second half.");
        } else {
            int max = arr[half];
            int secondMax = arr[half + 1];

            // swap if needed
            if (secondMax > max) {
                int temp = max;
                max = secondMax;
                secondMax = temp;
            }

            for (int i = half + 2; i < n; i++) {
                if (arr[i] > max) {
                    secondMax = max;
                    max = arr[i];
                } else if (arr[i] > secondMax && arr[i] != max) {
                    secondMax = arr[i];
                }
            }

            System.out.println("Maximum in second half: " + max);
            System.out.println("Second maximum in second half: " + secondMax);
        }

        sc.close();
    }
}
