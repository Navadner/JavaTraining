package DAY2;
import java.util.*;
public class ReverseOrder{
    static void Numbers(int n){
        for(int i = n;i >= 1;i--){
            System.out.println(i);
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Numbers(n);
        sc.close();
    }
}
