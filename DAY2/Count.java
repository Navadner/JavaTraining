package DAY2;
import java.util.*;
public class Count {
    public static void main(String[] args){
        int count = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:" );
        int num = sc.nextInt();
        for(int i = num; i > 0; i /= 10){
            count++;
        }
        sc.close();
        System.out.println("The number of digits is "+num+" is: "+count);
    }
}
