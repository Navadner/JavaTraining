package DAY8;
import java.util.*;
public class SumElements {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows: ");
        int rows = sc.nextInt();
        System.out.println("Enter columns: ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        
        System.out.println("Enter elements: ");
        for(int i = 0;i < rows; i++){
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        int sum = 0;
        for(int i = 0;i < rows; i++){
            for(int j = 0; j < cols; j++){
                sum += arr[i][j];
            }
        }
        System.out.println("sum: "+sum);
        sc.close();

    }
}
