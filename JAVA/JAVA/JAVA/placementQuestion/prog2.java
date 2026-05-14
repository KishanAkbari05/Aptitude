
import java.util.Map;

// Given two strings s1 and s2 consisting of lowercase characters, the task is to check 
// whether the two given strings are anagrams of each other or not. An anagram of a 
// string is another string that contains the same characters, only the order of characters 
// can be different.
// Input: s1 = “geeks” s2 = “kseeg”
// Output: true
// Explanation: Both the strings have the same characters with same frequency. So, 
// they are anagrams.
// Input: s1 = “allergy” s2 = “allergic”
// Output: false
// Explanation: Characters in both the strings are not the same. s1 has extra characters 
// ‘y’ and s2 has extra characters ‘i’ and ‘c’, so they are not anagrams.

public class prog2 {
    public static void main(String[] args){
        String s1 = "allergy";
        String s2 = "allergic";
        System.out.println(areAnagrams(s1, s2));
    }

    public static boolean areAnagrams(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false; // If lengths differ, they cannot be anagrams
        }

        Map<Character, Integer> Map1 = new java.util.HashMap<>();
        Map<Character, Integer> Map2 = new java.util.HashMap<>();

        // Count frequency of characters in s1
        for(char ch:s1.toCharArray()) {
            Map1.put(ch, Map1.getOrDefault(ch, 0) + 1);
        }
        // Count frequency of characters in s2  
        for(char ch:s2.toCharArray()) {
            Map2.put(ch, Map2.getOrDefault(ch, 0) + 1);
        }
        // Compare the frequency maps
        for (char ch : Map1.keySet()) {
            if (!Map2.containsKey(ch) || !Map2.get(ch).equals(Map1.get(ch))) {
                return false; // If any character count differs, they are not anagrams
            }
        }


        return true; // All counts are zero, so they are anagrams
        
    }
}
