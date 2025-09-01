package DAY5;
import java.util.*;
public class FibonacciRecursion {
    static int Fib(int n){
        if(n == 0){
            return 0;
        }else if(n == 1){
            return 1;
            }else{
                return Fib(n-1) + Fib(n-2);
            }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        int num = sc.nextInt();
        System.out.println("Fibonacci: "+Fib(num));
        sc.close();
    }
}
