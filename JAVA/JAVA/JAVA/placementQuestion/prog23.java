public class prog23 {
    public static void main(String[]args){
        int n=1234;
        int m=n;
        int num=0;

        while (n!=0){
            int i=n%10;
            num=num*10+i;
            n=n/10;
        }

        if(num==m){
            System.out.println("Number is Palindrom");;
        }
       else{
          System.out.println("Number is not palindrom");
       }
    }
}
