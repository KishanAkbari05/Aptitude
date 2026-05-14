
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class prog57 {
    
        public static int checkArray(int[] A) {
            // Check ascending order
            for (int i = 0; i < A.length - 1; i++) {
                if (A[i] > A[i + 1]) {
                    return 0;
                }
            }
    
            // Count frequency of each element
            Map<Integer, Integer> freqMap = new HashMap<>();
            for (int num : A) {
                freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            }
    
            // Check if any element occurs at least 3 times
            for (int count : freqMap.values()) {
                if (count < 3) {
                    return 0;
                }
            }
    
            return 1;
        }
    
        public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);

            System.out.println("Enter the number of elements in the array:");
            int n = sc.nextInt();

            int [] arr = new int[n];

           
            for(int i=0;i<n;i++){
                System.out.println("Enter the element :");
                arr[i] = sc.nextInt();

            }

            System.out.println("Reuslt : "+checkArray(arr));

        }
    
    
}
