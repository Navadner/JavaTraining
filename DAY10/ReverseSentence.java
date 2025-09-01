package DAY10;
public class ReverseSentence {
    public static void main(String[] args) {
        String str = "i love idli vada";
        String result = "";

        int start = 0;

        for (int i = 0; i <= str.length(); i++) {
            if (i == str.length() || str.charAt(i) == ' ') {
                String word = "";
                for (int j = i - 1; j >= start; j--) {
                    word += str.charAt(j);
                }
                result += word;
                if (i != str.length()) {
                    result += " ";
                }
                start = i + 1;
            }
        }
        System.out.println(result);
    }
}
