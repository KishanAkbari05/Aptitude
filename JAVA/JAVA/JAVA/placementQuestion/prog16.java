import java.util.Scanner;

public class prog16 {
     public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter the length of the Array:");
        // int n=sc.nextInt();
        // System.out.print("Enter the Number :");
        // int target=sc.nextInt();

        // int arr[]=new int[n];

        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }

        int arr[]={1, -2, 1, 0, 5};
        int target = 0;

        System.out.println(checkArray(arr , target ));
        

    }

    public static boolean checkArray(int arr[] , int t){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==t){
                    return true;
                }
            }
        }
        return false;
    }
}
