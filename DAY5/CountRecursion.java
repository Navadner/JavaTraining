package DAY5;
import java.util.*;
public class CountRecursion {
    static int Digits(int n){
        if(n == 0){
            return 0;
        }else{
            return 1+Digits(n/10);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        int num = sc.nextInt();
        if(num == 0){
            System.out.println("Count: 1");
        }
        System.out.println("Count: "+Digits(num));
         sc.close();
    }
}
