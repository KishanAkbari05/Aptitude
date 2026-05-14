import java.util.*;

public class prog8 {
    public static void main(String []args){
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter a number to find sum of first n natural number:");
        int n = sc.nextInt();

        countOfOddAndEven(n);
    }

    public static void countOfOddAndEven(int n){
        int odd=0;
        int even=0;

        while(n!=0){
            int i=n%10;
        if(i%2==0){
            even++;
        }
        else{
            odd++;
        }
        n=n/10;
        }
       System.out.println("Even count is:"+even);
       System.out.println("Odd count is:"+odd);

    }
}
