public class prog43 {
   public static void main(String[] args) {
    int[] arr={1,5,7,1};
    int k=6;
    int result = findPairs(arr, k) ;
    System.out.println(result);
   }
    public static int findPairs(int[] arr, int k) {
          int count = 0;
          for (int i = 0; i < arr.length; i++) {
                for (int j = i + 1; j < arr.length; j++) {
                 if (arr[i] + arr[j] == k) {
                      count++;
                 }
                }
          }
           return count;
     }
}
