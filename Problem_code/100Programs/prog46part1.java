import java.util.Scanner;

public class prog46part1 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number :");
    int  n = sc.nextInt();

    

    String octal = Integer.toOctalString(n);

    System.out.println("The octal value is: " + octal);


    }
}