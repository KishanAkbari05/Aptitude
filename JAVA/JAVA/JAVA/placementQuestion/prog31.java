import java.math.BigInteger;
import java.util.Scanner;

public class prog31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of D between the range of 0 to 9 :");
        int D=sc.nextInt();

        System.out.println("Enter the value of N between the range of 0 to 1000 :");
        int N=sc.nextInt();

        sumOfThose(D,N);
    }

    public static void sumOfThose(int D, int N){
        BigInteger largeNumber = new BigInteger("100000000000");
        BigInteger result = largeNumber.multiply(BigInteger.valueOf(D));

       while(N!=0){
        result = result.add(BigInteger.ONE);
        N--;
        System.err.println(result);
       }
       
    }
}
