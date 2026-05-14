import java.util.Scanner;

public class pattern7 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();
    

    //  for (int row=1;row<=n;row++){
    //     for (int col=n-row;col>=1;col--){
    //         System.out.print(" ");
    //     }
    //    for (int j=1;j<=row;j++){
    //     System.out.print("* ");
    //  }
    //  System.out.println(" ");
    // }

    for(int i=1; i<=n; i++) {
        for(int j=i; j<n; j++) {
        System.out.print(" ");
        }
        for(int k=1; k<=i; k++) {
        System.out.print("* ");
        }
        System.out.println();
       }
}
}
