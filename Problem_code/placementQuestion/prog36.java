import java.util.ArrayList;
public class prog36 {
    public static void main(String[] args) {
        int a[] = {1, 2, 3 ,4}; 
        int b[] = {4, 5, 6};  
        ArrayList<Integer> intersection = new ArrayList<>();
        int n = a.length;
        int m = b.length;
        
        System.out.print("Intersection of two arrays: ");
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i] == b[j]) {
                    if (!intersection.contains(a[i])) {
                        intersection.add(a[i]);
                    }
                }
            }
        }
       
        for (int num : intersection) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
 
 }
