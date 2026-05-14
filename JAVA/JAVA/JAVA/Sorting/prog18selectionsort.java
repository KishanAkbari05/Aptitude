import java.util.Scanner;

public class prog18selectionsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number of elements in the array");
    int n = sc.nextInt();

    int arr[]=new int[n];

       for(int i=0;i<n;i++){
        System.out.println("Enter the element :");
        arr[i]=sc.nextInt();
       }

       selectionSort(arr);
         System.out.println("Sorted array:");
         for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
    }
    
    }

    public static int[] selectionSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            int minIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j] < arr[minIndex]){
                    minIndex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;
        }

        return arr;
    }
}
