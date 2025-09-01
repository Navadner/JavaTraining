package DAY6;
import java.util.*;

public class SecondFirst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int half = n / 2; 

        if (half < 2) {
            System.out.println("Not enough elements in first half.");
        } else {
            int max = arr[0];
            int secondMax = arr[1];

            if (secondMax > max) {  
                int temp = max;
                max = secondMax;
                secondMax = temp;
            }

            for (int i = 2; i < half; i++) {
                if (arr[i] > max) {
                    secondMax = max;
                    max = arr[i];
                } else if (arr[i] > secondMax && arr[i] != max) {
                    secondMax = arr[i];
                }
            }

            System.out.println("Maximum in first half: " + max);
            System.out.println("Second maximum in first half: " + secondMax);
        }

        sc.close();
    }
}
