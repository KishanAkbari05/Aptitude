import java.util.Scanner;

public class Pattern6 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();
     int k=1;

     for (int row=1;row<=n;row++){
        for (int col=5;col>=row;col--){
            System.out.print(k);
            k++;
        }
        k=1;
        System.out.println(" ");
     }
    }
}
