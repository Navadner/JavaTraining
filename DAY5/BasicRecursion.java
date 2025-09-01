package DAY5;
public class BasicRecursion {
    static int Sequence(int n){
        if(n < 1){
            return 1;
        }else{
            return n*n-1;
        }
    }
    public static void main(String[] args) {
        int num = 5;
        System.out.println("THe number is:"+Sequence(num));
    }
}
