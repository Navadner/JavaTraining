package DAY2;
import java.util.*;

public class Factorial {
    public static void numbers(int num){
        int fact = 1;
        for(int i = num; i > 0; i--){  
            fact *= i;
        }
        System.out.println("Factorial of " + num + " = " + fact);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        numbers(num);
        sc.close();
    }
}
