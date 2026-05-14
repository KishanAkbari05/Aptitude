import java.util.Scanner;

public class prog47part2 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the Hexadecimal:");
    String  n = sc.nextLine();

    

   int decimal = Integer.parseInt(n, 16);

    System.out.println("The decimal value is: " + decimal);
}
}
