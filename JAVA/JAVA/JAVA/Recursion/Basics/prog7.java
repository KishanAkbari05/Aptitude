//print fibonacci series using recursion
// Leetcode question 509

import java.util.Scanner;

public class prog7 {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a number :");
        int a=0;
        int b=1;
        int n = sc.nextInt();
        System.out.println(a);
        System.out.println(b);
        Fibonacci(a,b,n-2);
    } 

    public static void Fibonacci(int a, int b, int n){

        if(n==0){
            return;
        }
       int c=a+b;
       System.out.println(c);
       Fibonacci(b,c,n-1);

    }
}
