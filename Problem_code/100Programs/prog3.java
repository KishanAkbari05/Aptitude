import java.util.*;

public class prog3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to find its factors:");
        int n = sc.nextInt();
        Iterativefactor(n);
    }
    public static void Iterativefactor(int n){
        for(int i=1;i<=n;i++){
            if(n%i==0){
                System.out.println("Factor is "+i);
            }
        }
    }
}
