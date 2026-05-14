
import java.util.ArrayList;

public class prog18 {
    public static void main(String[] args) {
        int n =4;
        int a[]={7,2,5,9};
        int m=5;
        int b[]={5,9,3,7,8};

        replaceWithZero(n,a,m,b);
    }

    public static void replaceWithZero(int n, int[]a,int m,int[]b) {
        ArrayList<Integer> list=new ArrayList<>();

        for(int i =0;i<n;i++){
            list.add(a[i]);
        }

        for(int j=0;j<m;j++){
            if (list.contains(b[j])) {
                list.add(0);
            }
            else{
                list.add(b[j]);
            }
        }
        for(int i =0;i<list.size();i++){
            System.out.print(list.get(i) + ",");
        }

    }
}
