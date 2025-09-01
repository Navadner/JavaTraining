package DAY6;
import java.util.Scanner;
public class SumEvenArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;

        
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] % 2 == 0) {  
                sum += arr[i];
            }
        }

        System.out.println("Sum of even elements = " + sum);
        sc.close();
    }
}
