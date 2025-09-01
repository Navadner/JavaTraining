package DAY5;
import java.util.Scanner;

public class PrimeRecursion {

    // Recursive function to check divisibility
    static boolean isPrimeRecursive(int n, int i) {
        // Base cases
        if (n <= 2) {
            return (n == 2); // 2 is prime
        }
        if (n % i == 0) {
            return false; // divisible → not prime
        }
        if (i * i > n) {
            return true; // checked all factors → prime
        }

        // Recursive call
        return isPrimeRecursive(n, i + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isPrimeRecursive(num, 2)) {
            System.out.println(num + " is a Prime number.");
        } else {
            System.out.println(num + " is NOT a Prime number.");
        }

        sc.close();
    }
}
