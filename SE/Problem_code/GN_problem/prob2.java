

public class prob2 {
   

        public static void main(String[] args) {
            String input = "123"; // You can take this as user input too
            System.out.println("Permutations of " + input + " are:");
            generatePermutations(input.toCharArray(), 0);
        }
    
        // Recursive method to generate permutations
        static void generatePermutations(char[] arr, int index) {
            if (index == arr.length - 1) {
                System.out.println(String.valueOf(arr));
                return;
            }
    
            for (int i = index; i < arr.length; i++) {
                swap(arr, index, i);  // swap current index with i
                generatePermutations(arr, index + 1);  // recurse for the rest
                swap(arr, index, i);  // backtrack
            }
        }
    
        // Utility method to swap characters in array
        static void swap(char[] arr, int i, int j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

