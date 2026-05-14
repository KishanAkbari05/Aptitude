import java.util.*;

public class prog1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();

        int[] arr=new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Sumofeven(arr);
    }

    public static void Sumofeven(int[] arr) {
       int s=0;
       for(int i=0;i<arr.length;i++){
        if(arr[i]%2==0){
            s=s+arr[i];
        }
       }
         System.out.println("Sum of even numbers in the array is: "+s);
    }
}
