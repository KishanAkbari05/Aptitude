import java.util.*;

public class prog4 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of lines :");
        int n = sc.nextInt();

        pascalTrinagle(n);

    }

    public static void pascalTrinagle(int n){
        int spaces =n;
        int number=1;

        for (int i = 0; i < n; i++) {
            
            for (int s = 0; s < n - i; s++) {
                System.out.print("  "); 
            }
    
             number = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(number + "   "); 
                number = number * (i - j) / (j + 1); 
            }
            System.out.println(); 
        }
    }
}
