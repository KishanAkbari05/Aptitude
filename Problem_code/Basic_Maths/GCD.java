import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number 1:");
        int n = sc.nextInt();

        System.out.print("Enter the number 2:");
        int m = sc.nextInt();

        int GCDnum = GCDnum(n,m);
        System.err.println(GCDnum);
    }
    public static int GCDnum(int n , int m){
       int num=0;
       int GCD=1;

       if(n>m){
        num=m;
       }
       else{
        num=n;
       }
      for (int i=1;i<=num;i++){
        if(n%i==0 && m%i==0){
            GCD=i;
        }
      }
      return GCD;
    }
}
