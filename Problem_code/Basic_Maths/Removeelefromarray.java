public class Removeelefromarray {

        // public static int removeElement(int[] nums, int val) {
        //     int k=0;
        //    for(int i=0;i<nums.length;i++){
        //      if(val==nums[i]){
        //         for(int j=i;j<nums.length-1;j++){
        //             nums[j]=nums[j+1];
        //             System.out.println("The modified array is: " + nums[j]);
        //         }
        //      }
        //    }
        //    for(int i=0;i<nums.length;i++){
        //         k++;
        //    }
        //    return k;
        // }
        public static int removeElement(int[] nums, int val) {
            int k = 0; // index for the new array (in-place)
            
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != val) {
                    nums[k] = nums[i];  // Only copy valid elements
                    k++;
                }
            }
        
            // Optional: Print modified array up to length k
            System.out.print("Modified array: ");
            for (int i = 0; i < k; i++) {
                System.out.print(nums[i] + " ");
            }
            System.out.println();
        
            return k; // Return new length
        }
        

        public static void main(String[] args) {
            int[] nums = {3,2,2,3};
            int val = 3;
            int result = removeElement(nums, val);
            System.out.println("The length of the array after removing element is: " + result);
            System.out.print("The modified array is: ");
            for (int i = 0; i < result; i++) {
                System.out.print(nums[i] + " ");
            }
        }

    
    }
