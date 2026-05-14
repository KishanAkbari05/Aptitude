import java.util.Scanner;

public class prog53 {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Number 1:");
        int n1=sc.nextInt();

        System.out.println("Enter the Number 2:");
        int n2=sc.nextInt();
        
        hammingDistance(n1,n2);
    }

    public static int hammingDistance(int n1,int n2){
        int xor=n1^n2;
        int count=0;
        int mask=1;

        //1st approch 
        // while(xor>0){
        //     count=count+(xor&1);
        //     xor=xor>>1;
        // }

        //2nd approch 
        for(int i=1;i<=32;i++){
            if((xor&mask)!=0){
                count++;
            }
            mask=mask<<1;
        }

        System.out.println("Hamming Distance is : "+count);
        return count;
    }
}
