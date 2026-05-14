import java.util.Scanner;

public class Pattern16 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();
     
     int k=65;
     for (int row=1;row<=n;row++){
        
        
        char c=(char)k;
        for (int col=1;col<=row;col++){
            
            System.out.print(c);
           
        }
        k++;
        System.out.println(" ");
     }
    }
}


