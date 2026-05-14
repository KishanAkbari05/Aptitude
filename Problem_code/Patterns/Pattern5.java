import java.util.Scanner;

public class Pattern5 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();

     for (int row=1;row<=n;row++){
        for (int col=n;col>=row;col--){
            System.out.print("*");
        }
        System.out.println(" ");
     }
    }
}
