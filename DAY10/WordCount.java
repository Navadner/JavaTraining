package DAY10;
import java.util.Scanner;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();   // read full sentence

        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);

            if (c != ' ' && !inWord) {
                inWord = true;
                count++;
            } else if (c == ' ') {
                inWord = false;
            }
        }

        System.out.println("Number of words: " + count);
        sc.close();
    }
}
