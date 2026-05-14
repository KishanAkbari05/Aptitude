import java.util.*;

public class Armstrong {
    public static String CheckArmstrong(int n){
        double sum=0;
        double m=n;
        int temp=n;
        double count=0;
        while(n!=0) {
            n=n/10;
           count++;
        }
        
        while (temp!=0 ){
            int k=temp%10;
            sum=sum+(Math.pow(k,count));
            temp=temp/10;
        }
       
        if(sum==m){
            return "Number is Armstrong";
        }
       else{
          return "Number is not Armstrong";
       }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number :");
        int n = sc.nextInt();

        String Armstrong=CheckArmstrong(n);
        System.err.println(Armstrong);
    }
}
