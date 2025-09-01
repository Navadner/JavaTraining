package DAY8;
import java.util.*;
public class SmallestArray {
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
        System.out.println("2D Array:");
        for(int i = 0;i < rows; i++){
            for(int j = 0; j < cols; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int smallest = arr[0][0];
        for(int i = 0; i < rows;i++){
            for(int j = 0; j < cols;j++){
                if(smallest > arr[i][j]){
                    smallest = arr[i][j];
                }
            }
        }
        System.out.println("Smallest element in array: "+smallest);
        sc.close();

    }
}
