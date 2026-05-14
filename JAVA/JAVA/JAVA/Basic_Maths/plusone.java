
import java.util.ArrayList;

public class plusone {
    public static void main(String[] args) {
        int[] nums = {0,0,1,1,2,3,3};
        

    }
    public static ArrayList<Integer> plusoneelement(int[] digits){
       ArrayList<Integer> numbers = new ArrayList<Integer>();
        for(int i=0; i<digits.length; i++) {
            if(digits[i]==digits[digits.length-1]){
                digits[digits.length-1]=digits[digits.length-1]+1;
                numbers.add(digits[digits.length-1]);
            }
            else{
                numbers.add(digits[i]);
            }
        }
       return(numbers);
    }
}
