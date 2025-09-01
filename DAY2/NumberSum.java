package DAY2;
import java.util.*;
public class NumberSum {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int sum = 0;
        int n = sc.nextInt();
        for(int i = 1;i <= n;i++){
            sum += i;
            }
        
        System.out.println("Sum of numbers: "+ sum);
        sc.close();
        
    }
}
