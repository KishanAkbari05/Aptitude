
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class prog29 {

    
        public static void main(String[] args) {
            int[] arr1 = {1, 2, 3, 4};
            int[] arr2 = {3, 4, 5, 6};
    
            printUniqueElements(arr1, arr2);
        }
    
        public static void printUniqueElements(int[] arr1, int[] arr2) {
            // Using sets for efficient lookup
            Set<Integer> set1 = new HashSet<>();
            Set<Integer> set2 = new HashSet<>();
    
            // Add elements of arr1 and arr2 to respective sets
            for (int num : arr1) set1.add(num);
            for (int num : arr2) set2.add(num);
    
            // Create result list
            ArrayList<Integer> result = new ArrayList<>();
    
            // Find elements in arr1 not in arr2
            for (int num : arr1) {
                if (!set2.contains(num)) {
                    result.add(num);
                }
            }
    
            // Find elements in arr2 not in arr1
            for (int num : arr2) {
                if (!set1.contains(num)) {
                    result.add(num);
                }
            }
    
            // Print result
            System.out.println("Unique elements: " + result);
        }
  
     
}
