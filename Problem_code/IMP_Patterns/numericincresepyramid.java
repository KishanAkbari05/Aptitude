import java.util.Scanner;

public class numericincresepyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows for the hollow square pattern: ");
        int n=sc.nextInt();

        System.out.print("Enter the number of cols for the hollow square pattern: ");
        int m=sc.nextInt();

        // pattern1
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //       System.out.print(j + " ");
        //     }
        //     System.out.println();
        // }

        // pattern2
        // for(int i=1;i<=n;i++){
        //     int k=1;
        //     for(int j=n;j>=i;j--){
        //       System.out.print(k + " ");
        //       k++;
        //     }
        //     System.out.println();
        // }

        // pattern3
        int k=1;
         for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
              System.out.print(k + " ");
              k++;
            }
            System.out.println();
        }
    }
}
