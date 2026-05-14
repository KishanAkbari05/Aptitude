//Print number 5 to 1 in recusion 

public class prog1 {
    public static void main (String[] args) {
        int n = 5;
        printNumber(n);
    }

    public static void printNumber(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printNumber(n-1);
    }
}
