//magic number 
import java.util.Scanner;
public class magicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n = sc.nextInt();

        if (isMagicNumber(n)) {
            System.out.println("The number is a magic number.");
        } else {
            System.out.println("The number is not a magic number.");
        }
    }

    public static boolean isMagicNumber(int n) {
        while (n >= 10) {
            n = sumOfDigits(n);
        }
        return n == 1;
    }

    public static int sumOfDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
}