import java.util.Scanner;

public class pattern11 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
     int n =sc.nextInt();

     System.out.print("Enter the Number of Coloumns: ");
     int m = sc.nextInt();

     int k=1;

     for (int row=1;row<=n;row++){
        for (int col=1;col<=row;col++){
           if((row+col)%2==0){
            System.out.print("1");
           }
           else{
            System.out.print("0");
           }
        }
        System.out.println(" ");
     }
    }
}
