import java.util.*;
public class happyNumber {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter The Number:");
        int n=sc.nextInt();

       

        if(happyNumber(n)){
            System.out.println("Number is happy Number");
        }
        else{
            System.out.println("Number is not happy Numbers");
        }
    }

    public static boolean  happyNumber(int n){
        HashSet<Integer> seen=new HashSet<>();

       while(n!=1 && !seen.contains(n)){
        seen.add(n);
        n=sumOfSquare(n);
       }
       return n==1;
    }

    public static int sumOfSquare(int n){
        int sum=0;
        while(n>0){
            int digit=n%10;
            sum = sum + (digit*digit);
            n=n/10;
        }
        return sum;
       }

}
