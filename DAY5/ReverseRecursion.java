package DAY5;
import java.util.*;

public class ReverseRecursion {
    static int reverse(int n) {
        if (n == 0) {
            return 0;
        }else{
        System.out.print(n % 10);
        return reverse(n / 10);  
        }         
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        System.out.print("Reversed: ");
        reverse(num);
        sc.close();
    }
}
