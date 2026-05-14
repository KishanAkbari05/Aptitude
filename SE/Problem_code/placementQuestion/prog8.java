import java.util.*;

public class prog8 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of the Array:");
        int n=sc.nextInt();

        int arr[]=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        reverseArray(arr);

    }

    public static void reverseArray(int arr[]){

        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }
    }
}
