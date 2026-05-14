import java.util.Scanner;

public class palindromtraingle {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for the hollow square pattern: ");
        int n=sc.nextInt();

        System.out.print("Enter the number of cols for the hollow square pattern: ");
        int m=sc.nextInt();

        for(int i=1;i<=n;i++){
            // Print leading spaces
            for(int j=i; j<n; j++) {
                System.out.print(" ");
            }
            
            // Print decreasing numbers
            for(int j=i; j>=1; j--) {
                System.out.print(j);
            }
            
            // Print increasing numbers
            for(int j=2; j<=i; j++) {
                System.out.print(j);
            }
            
            // Move to the next line
            System.out.println();
        }
    }
}
