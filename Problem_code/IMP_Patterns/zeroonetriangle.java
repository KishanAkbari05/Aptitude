
import java.util.Scanner;

public class zeroonetriangle {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for the hollow square pattern: ");
        int n=sc.nextInt();

        System.out.print("Enter the number of cols for the hollow square pattern: ");
        int m=sc.nextInt();

       for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
            if((i+j)%2==0){
                System.out.print("1 ");
            } else {
                System.out.print("0 ");
            }
        }
        System.out.println();
       }
    }
}
