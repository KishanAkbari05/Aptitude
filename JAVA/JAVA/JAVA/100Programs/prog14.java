import java.util.*;

public class prog14{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter the Hours:");
        int h=sc.nextInt();

        System.out.println("Enter the Minutes:");
        int m=sc.nextInt();

        double angle=angleBetweenHourAndMinute(h,m);
        System.out.println("The angle between hour and minute hand is: "+angle+" degrees");
    }
 
    public static double  angleBetweenHourAndMinute(int h,int m){
        double hourAngle = (h % 12) * 30 + (m * 0.5);
        double minuteAngle=m*6;
 
         double angle=Math.abs(hourAngle - minuteAngle);
         angle=Math.min(360-angle,angle);
 
         return angle;



    }
}
