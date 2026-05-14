public class prob4 {

        public static String expand(String input) {
            String result = "";
    
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (i + 1 < input.length() && Character.isDigit(input.charAt(i + 1))) {
                    int count = input.charAt(i + 1) - '0';
    
                    for (int j = 0; j < count; j++) {
                        result += ch; 
                    }
                    i++; 
                } else {
                    result += ch;
                }
            }
    
            return result;
        }
    
        public static void main(String[] args) {
            String input = "a2b2c3";
            String output = expand(input);
            System.out.println("Output: " + output); 
        }
    }
