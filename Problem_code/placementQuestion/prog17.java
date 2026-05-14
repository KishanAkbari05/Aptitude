public class prog17 {
    public static void main (String []args){
        int arr[] = {5, 4, 1, 7, 8};

        largestSubarray(arr);
    }


    public static void largestSubarray(int[] arr){
        int k=0;
        int sum=0;
        int largestsum=0;
        while(k!=arr.length){
            for(int i=k;i<arr.length;i++){
                sum=sum+arr[i];
            }
            largestsum=Math.max(largestsum, sum);
            sum=0;
            k++;
        }

        System.out.println(largestsum);
    }
}
