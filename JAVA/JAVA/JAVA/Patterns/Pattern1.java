import java.util.*;

public class Pattern1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

     System.out.print("Enter the number of m: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of n: ");
     int m = sc.nextInt();

     for (int row=1;row<=n;row++){
        for (int col=1;col<=m;col++){
            System.out.print("* ");
        }
        System.out.println(" ");
     }
    }
}
