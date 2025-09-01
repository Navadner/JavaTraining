package DAY3;
import java.util.Scanner;

public class TotalFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Input number
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        int count = 0;
        // Count factors up to sqrt(n)
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                count += (i == n / i) ? 1 : 2;  // If divisors are equal, count once
            }
        }
        
        // Output result
        System.out.println("Total factors of " + n + " = " + count);
        
        sc.close();
    }
}
