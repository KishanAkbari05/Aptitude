
import java.util.*;

public class prog5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        secondLargestSecondSmalles(n, arr);
    }

    public static void secondLargestSecondSmalles(int n, int arr[]) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap arr[j] and arr[j+1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        int smallelement = arr[0];
        int secondsmallest = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] != smallelement) {
                secondsmallest = arr[i];
                break;
            }
        }

        int firstLargest = arr[n - 1]; // Last element (largest)
        int secondLargest = -1;

        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] != firstLargest) {
                secondLargest = arr[i]; // First number that is different from the largest
                break;
            }
        }

        if (secondsmallest == -1 || secondLargest == -1) {
            System.out.println("Not enough unique elements to find second smallest and second largest.");
        } else {
            int diff = secondLargest - secondsmallest;
            System.out.println("Difference: " + diff);
        }
    }
}
