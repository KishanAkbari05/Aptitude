import java.util.*;

public class prog7 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int a=0;
        int b=1;
        System.out.println("Enter a number to find sum of first n natural number:");
        int n = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        Fibonacci(a,b,n-2);
    }

    public static void Fibonacci(int a,int b,int n){
        for(int i=0;i<=n;i++){
            int c=a+b;
            System.out.println(c);
            a=b;
            b=c;
        }
    }
}
