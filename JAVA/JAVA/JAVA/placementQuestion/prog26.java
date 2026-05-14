public class prog26 {
    public static void main(String[] args) {
        String s="Introduction to Python";

        checkLowerAndUpper(s);
    }

    public static void checkLowerAndUpper(String s){
        int lower = 0;
        int upper = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') { // Check if it's an alphabet
               lower++;
            }
            else if (ch >= 'A' && ch <= 'Z') { // Check if it's an alphabet
               upper++;
            }
        }
        System.out.println("Upper :" + upper);
        System.out.println("Lower :" + lower);



    }
}
