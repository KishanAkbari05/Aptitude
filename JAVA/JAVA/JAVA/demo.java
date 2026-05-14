import java.util.*;

public class demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number:");
        int n=sc.nextInt();

        palindrome(n);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);

    }

    public static void palindrome(int n){
        int m=n;
        int digit=0;
        while(m>0){
            int temp=m%10;
            digit=digit*10+temp;
            m=m/10;
        }

        if(n==digit){
            System.out.println("Palindrom");
        }
        else{
            System.out.println("not palindrom");
        }
    }

    

}
