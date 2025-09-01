package DAY5;
import java.util.*;

public class EvenSum {
    static int sumDigits(int n) {
        if (n == 0) {
            return 0;
        }else{
            if(n % 2 == 0){
        return (n % 10) + sumDigits(n / 10); 
            }else{
                return sumDigits(n / 10);
            }
        }
        }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        System.out.println("Sum of digits = " + sumDigits(num));
        sc.close();
    }
}
 
