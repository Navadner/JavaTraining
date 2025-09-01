package DAY10;
public class AnagramCheck {
    public static void main(String[] args){
        String str1 = " ad";
        String str2 = "bc";

        str1 = str1.replaceAll(" ", "");
        str2 = str2.replaceAll(" ", "");

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        if(str1.length() != str2.length()){
            System.out.println("not a anagram");
        }
          int[] count = new int[26];

        for (int i = 0; i < str1.length(); i++) {
            count[str1.charAt(i) - 'a']++;
            count[str2.charAt(i) - 'a']--;
        }

        for (int c : count) {
            if (c != 0) {
                System.out.println("Not Anagrams");
                return;
            }
        }
         System.out.println("Anagrams");
    }
}

