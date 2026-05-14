
import java.util.Scanner;

public class numberTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for the hollow square pattern: ");
        int n=sc.nextInt();

        System.out.print("Enter the number of cols for the hollow square pattern: ");
        int m=sc.nextInt();

        for(int i=1; i<=n; i++) {
            for(int j=i; j<n; j++) {
            System.out.print(" ");
            }
            for(int k=1; k<=i; k++) {
            System.out.print( i + " ");
            }
            System.out.println();
           }
    }
}
