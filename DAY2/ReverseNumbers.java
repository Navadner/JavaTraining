package DAY2;
import java.util.*;

public class ReverseNumbers {
    public static void reverseList(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] numbers = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }
        reverseList(numbers);
        System.out.println("Reversed list:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
