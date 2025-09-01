package DAY5;
import java.util.*;

public class ProductDigit{
    static int productDigits(int n) {
        if (n == 0) {
            return 1;
        }else{
        return (n % 10) * productDigits(n / 10); 
        }
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        System.out.println("Product of digits = " + productDigits(num));
        sc.close();
    }
}
//sum of square of digit check if prime