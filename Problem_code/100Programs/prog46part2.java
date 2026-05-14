import java.util.Scanner;

public class prog46part2 {
    public static void main(String[] args) {
        
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the octal:");
    String  n = sc.nextLine();

    

    int decimal = Integer.parseInt(n,8);

    System.out.println("The decimal value is: " + decimal);
}
}