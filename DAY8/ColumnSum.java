package DAY8;
import java.util.*;

public class ColumnSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] arr = new int[rows][cols];

       
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        
        for(int j = 0; j < cols; j++){
            int sum = 0;
            for(int i = 0; i < rows; i++){
                sum += arr[i][j];
            }
            System.out.println("Sum of row " + (j+1) + ": " + sum);
        }

        sc.close();
    }
}
