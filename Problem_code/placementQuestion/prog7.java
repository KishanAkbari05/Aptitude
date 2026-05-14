import java.util.*;

public class prog7 {
    public static void main(String[] args) {
        Scanner sc =new Scanner  (System.in);
        System.out.println("Enter the Number :");
        int n = sc.nextInt();

        fibaonacci(n);

    }

    public static void fibaonacci(int n) {
        ArrayList<Integer> fib = new ArrayList<>();
        int a = 0, b = 1;
        fib.add(a);
        fib.add(b);
        for (int i = 2; i < n; i++) {
            int c = a + b;
            fib.add(c);
            a = b;
            b = c;
        }

        int start=0;
        int end = fib.size() - 1;
    
        for (int i = fib.size() - 1; i >= 0; i--) {
            System.out.print(fib.get(i) + " ");
        }


    }


}
