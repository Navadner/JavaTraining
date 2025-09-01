package DAY3;
import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int sq = num * num;
        String numStr = String.valueOf(num);
        String sqStr = String.valueOf(sq);

        if (sqStr.endsWith(numStr))
            System.out.println(num + " is an Automorphic Number.");
        else
            System.out.println(num + " is NOT an Automorphic Number.");

        sc.close();
    }
}
