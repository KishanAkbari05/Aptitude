
import java.util.ArrayList;
import java.util.Collections;

public class prog25 {
    public static void main(String[] args) {
        int arr1[]={1, 12, 15, 26, 38};
        int arr2[]={2, 13, 17, 30, 45};

        findMedian(arr1,arr2);
    }

    public static void findMedian(int arr1[] ,  int[] arr2){
        ArrayList<Integer>myList=new ArrayList<>();
        int median =0;

        for(int i=0;i<arr1.length;i++){
            myList.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            myList.add(arr2[i]);
        }

        Collections.sort(myList);
        System.out.println(myList);

        if((myList.size()%2)==0){
            System.out.println(myList.get(myList.size()/2));
            System.out.println(myList.get((myList.size()/2) - 1));
            median=(myList.get(myList.size()/2) + myList.get((myList.size()/2) - 1)) / 2;
        }
        else {
            System.out.println(myList.get(myList.size()/2));
            median=myList.get(myList.size()/2) ;
        }
        System.out.println("median is :" + median);
    }
}
