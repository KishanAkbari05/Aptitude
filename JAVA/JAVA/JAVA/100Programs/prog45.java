import java.util.Scanner;

public class prog45 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number :");
    String  n = sc.nextLine();

    int decimal = Integer.parseInt(n, 16);

    String octal = Integer.toOctalString(decimal);

    System.out.println("The decimal value is: " + octal);


    }
}
