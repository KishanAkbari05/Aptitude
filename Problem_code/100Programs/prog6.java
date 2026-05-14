import java.util.Scanner;

public class prog6 {
   public static  void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a number:");
        int n=sc.nextInt();

        pattern1(n);
        
    }

    public static void pattern1(int n){
        int k=1;
        for (int row=1;row<=n;row++){
            for (int col=1;col<=row;col++){
                System.out.print(k);
                k++;
            }
            k=1;
            System.out.println(" ");
         }
        }
    }

