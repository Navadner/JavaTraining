package DAY2;
import java.util.*;
public class NumbersMultiplication{
    static void Multiplication(int n){
        for(int i = 1;i <= 10;i++){
            System.out.println(n+" * "+i+" = "+n*i);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Multiplication(n);
        sc.close();
    }
}
