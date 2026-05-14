
public class mostrepeatingchar {
        public static void main(String[] args) {
            String input = "darshan Hello from ";
            String[] words = input.split(" ");
            
            String resultWord = "";
            int maxRepeat = 0;
    
            for (String word : words) {
                int[] count = new int[256];  // ASCII size
                int localMax = 0;
    
                for (char ch : word.toCharArray()) {
                    count[ch]++;
                    if (count[ch] > localMax) {
                        localMax = count[ch];
                    }
                }
    
                if (localMax > maxRepeat) {
                    maxRepeat = localMax;
                    resultWord = word;
                }
            }

    
            System.out.println("Word with most repeating character: " + resultWord);
        }
    
}
