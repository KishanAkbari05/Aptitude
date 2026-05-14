
import java.util.Scanner;

public class prog26 {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Binary Number :");
        int n=sc.nextInt();

        binaryToDecimal(n);

    }

    public static void binaryToDecimal(int n){
        int decimal=0;
        int pv=1;

        while(n>0){
            int lastDigit=n%10;
            n=n/10;
            decimal=decimal+lastDigit*pv;
            pv=pv*2;
        }

        System.out.println("Decimal Number is : "+decimal);
    }
}
