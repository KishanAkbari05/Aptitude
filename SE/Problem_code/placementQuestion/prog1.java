// Given two sorted arrays of sizes m and n respectively, the task is to find the element 
// that would be at the k-th position in the final sorted array formed by merging these 
// two arrays.
// Input: a[] = [2, 3, 6, 7, 9], b[] = [1, 4, 8, 10], k = 5
// Output: 6
// Explanation: The final sorted array is [1, 2, 3, 4, 6, 7, 8, 9, 10]
// The 5th element is 6.
// Input: a[] = [100, 112, 256, 349, 770], 
//  b[] = [72, 86, 113, 119, 265, 445, 892], k = 7
// Output: 256
// Explanation: The final sorted array is 
// [72, 86, 100, 112, 113, 119, 256, 265, 349, 445, 770, 892].
// The 7th element is 256.


import java.util.*;

public class prog1 {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);

        // System.out.println("enter length of 1st Array ; ");
        // int n=sc.nextInt();

        // System.out.println("enter length of 2nd Array ; ");
        // int m=sc.nextInt();

        // System.out.println("enter the kth element ; ");
        // int k=sc.nextInt();

         int arr1[] ={100, 112, 256, 349, 770};
         int arr2[] = {72, 86, 113, 119, 265, 445, 892};
         int k = 7;

        //  for(int i=0;i<n;i++){
        //     System.out.println("Enter the element of 1st array :");
        //     arr1[i]=sc.nextInt();
        //    }

        //    for(int i=0;i<m;i++){
        //     System.out.println("Enter the element of 2nd array :");
        //     arr2[i]=sc.nextInt();
        //    }
           
          returnKthelement(arr1,arr2 , k);

        
    }

    public static void returnKthelement(int arr1[],int arr2[] , int k){
        ArrayList<Integer>myList=new ArrayList<>();

        for(int i=0;i<arr1.length;i++){
            myList.add(arr1[i]);
        }

        for(int i = 0; i < arr2.length; i++) {
            myList.add(arr2[i]);
        }

        Collections.sort(myList);
      
        int number = myList.get(k-1);
        System.out.println(number);
       
    } 
    
}
