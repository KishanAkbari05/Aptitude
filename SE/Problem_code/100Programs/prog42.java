
import java.util.ArrayList;

public class prog42 {
    public static void main(String[] args) {
        int[] arr = {1,3, -1, -3,5,3,6,7};
        int k=3;

        slidingWindow(arr,k);
        
    }

    public static void slidingWindow(int[]arr,int k){
        ArrayList<Integer> list=new ArrayList<>(); 
        System.out.println(arr.length-3);
        for (int i = 0; i <= arr.length - k; i++) {
            int max = Integer.MIN_VALUE;
            for (int j = i; j < i + k; j++) {
                if (arr[j] > max) {
                    max = arr[j];
                }
            }
            list.add(max);
        }
        for(int i =0;i<list.size();i++){
            System.out.print(list.get(i)+",");
        }
    }
}
