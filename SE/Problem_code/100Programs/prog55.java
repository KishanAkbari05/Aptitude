
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class prog55 {
    public static int sameFreqSumArray(int [] A){
        Map<Integer,Integer> myList= new HashMap<>();
        for(int i=0;i<A.length;i++){
            myList.put(A[i],myList.getOrDefault(A[i],0)+1);
        }
        int sum=0;
        for (int count : myList.values()) {
            sum=sum+(count*count);
        }

        return sum;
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

            System.out.println("Reuslt : "+sameFreqSumArray(arr));

        }
}
