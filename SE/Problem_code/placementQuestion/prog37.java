import java.util.Scanner;

public class prog37 {



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        int rows = scanner.nextInt();

        for (int i = 1; i <= rows; i++) {
            int end = 2 * i - 1;  // Length of each row: 1, 3, 5, 7, ...
            for (int j = 1; j <= end; j++) {
                System.out.print(j);
            }
            System.out.println();
        }

        scanner.close();
    }
}


