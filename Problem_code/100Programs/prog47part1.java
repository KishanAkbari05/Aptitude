import java.util.Scanner;

public class prog47part1 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the Decimal Number:");
    int  n = sc.nextInt();

    

    String hexadecimal = Integer.toHexString(n).toUpperCase();

    System.out.println("The decimal value is: " + hexadecimal);
}
}
