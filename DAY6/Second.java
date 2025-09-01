package DAY6;
import java.util.Scanner;
public class Second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
             
                }

        int maxfirst = arr[n/2];
        for(int i = (n/2)+1; i < n; i++){
            if(arr[i] > maxfirst){
                maxfirst = arr[i];
            }
            System.out.println("The highest digit in second half or array: "+maxfirst);
            sc.close();
        }
        
        }

    }

