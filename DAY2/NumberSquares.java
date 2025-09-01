package DAY2;
import java.util.*;
public class NumberSquares{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1;i <= n;i++){
            System.out.println(i*i);
        }
        sc.close();
    }
}
