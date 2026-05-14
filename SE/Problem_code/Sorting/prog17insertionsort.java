import java.util.Scanner;
public class prog17insertionsort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    System.out.println("Enter the number of elements in the array");
    int n = sc.nextInt();

    int arr[]=new int[n];

       for(int i=0;i<n;i++){
        System.out.println("Enter the element :");
        arr[i]=sc.nextInt();
       }

       insertionSort(arr);
         System.out.println("Sorted array:");
         for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
    }
    
    }
    public static int[] insertionSort(int arr[]) {
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key; 
        }
        return arr;
    }
}