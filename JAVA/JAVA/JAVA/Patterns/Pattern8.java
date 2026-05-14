
import java.util.Scanner;

public class Pattern8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the Number of row:");
        int n=sc.nextInt();

        System.out.print("Enter the Number of Coloumns:");
        int m=sc.nextInt();

        for (int rows=1; rows<=n; rows++){
           for (int cols=5; cols>=rows; cols--){
            System.out.print("*");
           }
           for(int j=0;j<=5;j++){
            System.out.print(" ");
           }
           System.out.println(" ");

    }
}
}
