package DAY7;
import java.util.*;

public class InsertElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        
        System.out.print("Enter element to insert: ");
        int element = sc.nextInt();
        System.out.print("Enter index to insert at: ");
        int index = sc.nextInt();

        int[] newArr = new int[n + 1];

        for (int i = 0; i < index; i++) {
            newArr[i] = arr[i];
        }

        newArr[index] = element; 

        for (int i = index; i < n; i++) {
            newArr[i + 1] = arr[i]; 
        }

        System.out.println("Array after insertion: " + Arrays.toString(newArr));
        sc.close();
    }
}
