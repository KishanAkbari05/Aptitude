import java.util.Scanner;
public class prog38 {
  


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input: ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            // Increasing part
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }

            // Decreasing part
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }

            System.out.println();
        }

        scanner.close();
    }
}


