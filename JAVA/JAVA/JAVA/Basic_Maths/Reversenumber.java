import java.util.*;

public class Reversenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number :");
        int n = sc.nextInt();

        int ReverNumber=Reversenum(n);
        System.err.println(ReverNumber);


    }

    public static int Reversenum(int n){
        int num=0;

        while(n!=0){
            int i=n%10;
            num=num*10+i;
            n=n/10;

        }


        return num;

    }
}
  