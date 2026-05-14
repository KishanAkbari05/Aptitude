import java.util.ArrayList;
import java.util.Scanner;

public class prog72 {
     public static void main(String[] args) {
            Scanner sc =new Scanner(System.in);

            System.out.println("Enter the number of elements in the array:");
            int n = sc.nextInt();

            int [] arr = new int[n];

           
            for(int i=0;i<n;i++){
                System.out.println("Enter the element :");
                arr[i] = sc.nextInt();

            }
            sumOfMaxArr(arr);

        }

        public static void sumOfMaxArr(int []n){

            ArrayList<Integer> myList = new ArrayList<>();
            ArrayList<Integer> myList2 = new ArrayList<>();
            int sum =0;
            int result=0;
            for(int i=0;i<n.length;i++){
                while(i!=0){
                    int a=i%10;
                    sum=sum+a;
                    i=i/10;
                }
                myList.add(sum);
               System.out.println("Sum is : "+sum);
                sum=0;
            }
             // for(int i=0;i<myList.size();i++){
            //     for(int j=i+1;j<myList.size();j++){
            //         if(myList.get(i)==myList.get(j)){
            //             result = n[i]+n[j];
            //         }
            //             myList2.add(result);
            //         }
            //     }

            //     int max=Collections.max(myList2);
            //     System.out.println("Max is : "+max);
           
        }
    }
        

