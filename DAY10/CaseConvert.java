package DAY10;
import java.util.*;
public class CaseConvert {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        for(int i = 0; i < s.length();i++){
         char res =   s.charAt(i);
         if(res >= 97 && res <= 122){
            res-=32;
         }
         char resu = (char)res;
         System.out.print(resu);
        }
        sc.close();
    }
}
