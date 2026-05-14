import java.util.Scanner;

public class prog5 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to find the Summation:");
        int n=sc.nextInt();
        
        // System.out.println(summation(n));
        System.out.println(summationRecursion(n));
    }

    public static int summation(int n){
        int sum=0;

        while(n!=0){
            int i=n%10;
            sum=sum+i;
             n=n/10;
        }
        return sum;
    }

    public static int summationRecursion(int n){
        if(n==0){
            return 0;
        }
        return (n % 10) + summationRecursion(n / 10);
    }
}

