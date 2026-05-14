//sum of first n natural number

import java.util.*;
public class prog2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a number to find sum of first n natural number:");
        int n = sc.nextInt();
        int sum = sumOfNaturalNumbers(n);
        System.out.println("Sum of first " + n + " natural numbers is: " + sum);
    }

    public static int sumOfNaturalNumbers(int n){
        if(n==0){
            return 0;
        }
        else{
            return n + sumOfNaturalNumbers(n-1);
        }
    }
}
