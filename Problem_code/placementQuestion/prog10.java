
// Given a string S and a character ‘c’, the task is to count the occurrence of the given 
// character in the string.
// Input: S = “geeksforgeeks” and c = ‘e’
// Output: 4
// Explanation: ‘e’ appears four times in str.
// Input: S = “abccdefgaa” and c = ‘a’
// Output: 3
// Explanation: ‘a’ appears three times in str.
import java.util.Map;
public class prog10 {
    public static void main(String[] args) {
        String S = "geeksforgeeks";
        char c = 'e';
        countOccurance1(S, c);
        countOccurance2(S, c);
    }

    public static void countOccurance1(String S, char c) {
        int count = 0;
        for (int i = 0; i < S.length(); i++) {
            if (S.charAt(i) == c) {
                count++;
            }
        }
        System.out.println("The character '" + c + "' occurs " + count + " times in the string.");
    }

    // or using the HashMap
    public static void countOccurance2(String S, char c) {
        Map<Character, Integer> charCountMap = new java.util.HashMap<>();
        
        // Count frequency of each character in the string
        for (char ch : S.toCharArray()) {
            charCountMap.put(ch, charCountMap.getOrDefault(ch, 0) + 1);
        }
        
        // Get the count of the specified character
        int count = charCountMap.getOrDefault(c, 0);
        System.out.println("The character '" + c + "' occurs " + count + " times in the string.");
    }
}
