package DAY8;
import java.util.*;

public class SecondSmallest {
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

        
        int[] flat = new int[rows * cols];
        int k = 0;
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                flat[k++] = arr[i][j];
            }
        }

        
        Arrays.sort(flat);

        
        int second = -1;
        for(int i = 1; i < flat.length; i++){
            if(flat[i] != flat[0]){ 
                second = flat[i];
                break;
            }
        }

        if(second == -1){
            System.out.println("No second smallest (all equal).");
        } else {
            System.out.println("Second smallest: " + second);
        }

        sc.close();
    }
}
