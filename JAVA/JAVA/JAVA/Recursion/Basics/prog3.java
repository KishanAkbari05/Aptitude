//find the factorial of the n numbers
import java.util.Scanner;

public class prog3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a number to find sum of first n natural number:");
        int n = sc.nextInt();
        int factorial = Factorial(n);
        System.out.println("Factorial of first " + n + " natural numbers is: " + factorial);
    }

    public static int Factorial(int n){
        if(n==1){
             return 1;
        }
       
        return n * Factorial(n-1);
        
    }
}
