//TO check string is palindrome or not
public class prog24 {
   public static void main(String[]args){
        String s ="level";
        String m = s;
        String num = "";
        for(int i = s.length() - 1; i >= 0; i--) {
            num += s.charAt(i);
        }
        if(num.equals(m)){
            System.out.println("String is Palindrome");
        }
        else{
            System.out.println("String is not Palindrome");
        }
   } 
}
