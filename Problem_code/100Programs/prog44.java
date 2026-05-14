import java.util.Scanner;

public class prog44 {

    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number of elements in the array");
    String n = sc.nextLine();

    int decimal = Integer.parseInt(n, 8);

    String hexadecimal = Integer.toHexString(decimal).toUpperCase();
    System.out.println("The decimal value is: " + decimal);
    }    
}
