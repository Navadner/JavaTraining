package DAY2;
import java.util.*;
public class ReversePrint {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number: ");
    int num = sc.nextInt();
    while(num > 0){
        int a = num % 10;
        System.out.print(a);
        num = num/10;
    }
    sc.close();
    }
}
