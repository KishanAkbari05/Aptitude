import java.util.Scanner;

public class happyNumber {
    // Method to check if a number is a Happy Number
    public static boolean isHappy(int num) {
        while (num != 1 && num != 4) {
            num = getSumOfSquares(num);
        }

        return num == 1;
    }

    // Helper method to calculate sum of squares of digits
    private static int getSumOfSquares(int num) {
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;
            sum += digit * digit;
            num = num / 10;
        }
        return sum;
    }

    // Main method to run the code
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check if it's a Happy Number: ");
        int number = sc.nextInt();

        if (isHappy(number)) {
            System.out.println(number + " is a Happy Number.");
        } else {
            System.out.println(number + " is NOT a Happy Number.");
        }

        sc.close();
    }
}

