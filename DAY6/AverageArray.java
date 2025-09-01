package DAY6;
import java.util.Scanner;
public class AverageArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        double sum = 0;

        
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
             sum += arr[i];
                }

        System.out.println("Average of even elements = " + sum/n);
        sc.close();
    }
}
