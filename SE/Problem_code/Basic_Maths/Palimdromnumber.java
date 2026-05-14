import java.util.Scanner;

public class Palimdromnumber {
    public static String PalindromeNumber(int n){
        int m=n;
        int num=0;

        while (n!=0){
            int i=n%10;
            num=num*10+i;
            n=n/10;
        }

        if(num==m){
            return "Number is Palindrom";
        }
       else{
          return "Number is not Palindrom";
       }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number :");
        int n = sc.nextInt();

        String PalindromeNumber=PalindromeNumber(n);
        System.err.println(PalindromeNumber);


    }
}
