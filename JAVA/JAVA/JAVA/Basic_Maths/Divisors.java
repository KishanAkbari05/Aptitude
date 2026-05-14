
import java.util.*;

public class Divisors {
    public static ArrayList<Integer> myNumbers(int n)    {
    ArrayList<Integer> numbers = new ArrayList<Integer>();
        for(int i=0; i<=n; i++) {
            if(i%n==0){
                numbers.add(i);
            }
        }
    return(numbers);
}
public static void main(String[] args) {
    Scanner sc=new  Scanner(System.in);

    System.out.print("Enter the number :");
        int n = sc.nextInt();

        System.err.println(myNumbers(n));

}
}
