public class prog21 {
    public static void main(String[]args){
        String s= "geeks for geeks";

        countVowelsAndConsonants(s);
    }

    public static void countVowelsAndConsonants(String s){
            int vowels = 0, consonants = 0;
            s = s.toLowerCase(); // Convert to lowercase for easy comparison
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
    
                if (ch >= 'a' && ch <= 'z') { // Check if it's an alphabet
                    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }

            System.out.println("Number of vowels: " + vowels);
            System.out.println("Number of consonants: " + consonants);

        
    }
}
