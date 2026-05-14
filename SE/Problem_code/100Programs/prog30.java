import java.util.Scanner;

public class prog30 {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Binary Number :");
        int n=sc.nextInt();

        // decimalToBinary(n);
        decimalToBinaryBitwise(n);

    }

    //Decimal to binary using normal method
    // public static void decimalToBinary(int n){
    //     int binary=0;
    //     int pv=1;

    //     while(n>0){
    //         int lastDigit=n%2;
    //         n=n/2;
    //         binary=binary+lastDigit*pv;
    //         pv=pv*10;
    //     }

    //     System.out.println("Binary Number is : "+binary);
    // }


    //Decimal to binary using bitwise operators
    public static void decimalToBinaryBitwise(int n){
        for(int i=31;i>=0;i--){
            int bit=(n>>i)&1;
            if((bit & 1 ) > 0){
                System.out.print("1");
            }else{
                System.out.print("0");
            }
        }
    }

}
