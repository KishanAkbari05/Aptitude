import java.util.Scanner;

public class Pattern15 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();
     
    
     for (int row=1;row<=n;row++){
        
        int k=65;
        for (int col=5;col>=row;col--){
            char c=(char)k;
            System.out.print(c);
            k++;
        }
        System.out.println(" ");
     }
    }
}

