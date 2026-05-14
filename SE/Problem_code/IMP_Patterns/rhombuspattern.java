public class rhombuspattern {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter the number of rows for the rhombus pattern: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            // Print stars
            for (int k = 1; k <= n; k++) {
                System.out.print(". ");
            }
            System.out.println();
        }
    }
}
