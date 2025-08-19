package stringPrograms;

import java.util.HashMap;
import java.util.Map;

public class Anagaram_Collection {

	 public static boolean areAnagrams(String str1, String str2) {
	        // Removing spaces and converting to lowercase for case-insensitive comparison
	        String cleanedStr1 = str1.replaceAll("\\s", "").toLowerCase();
	        String cleanedStr2 = str2.replaceAll("\\s", "").toLowerCase();

	        // Check if the lengths are the same
	        if (cleanedStr1.length() != cleanedStr2.length()) {
	            return false;
	        }

	        // Use a map to count character frequencies in the first string
	        Map<Character, Integer> charFrequencyMap = new HashMap<>();

	        for (char c : cleanedStr1.toCharArray()) {
	            charFrequencyMap.put(c, charFrequencyMap.getOrDefault(c, 0) + 1);
	        }
	        
	        // Decrement character frequencies in the map for the second string
	        for (char c : cleanedStr2.toCharArray()) {
	            if (!charFrequencyMap.containsKey(c)) {
	                return false;  // If a character in str2 is not present in str1, they are not anagrams
	            }

	            int frequency = charFrequencyMap.get(c);
	            if (frequency == 1) {
	                charFrequencyMap.remove(c);
	            } else {
	                charFrequencyMap.put(c, frequency - 1);
	            }
	        }

	        // If the map is empty, all characters were matched
	        return charFrequencyMap.isEmpty();
	    }

	    public static void main(String[] args) {
	        String testStr1 = "listin";
	        String testStr2 = "silint";

	        System.out.println(testStr1 + " and " + testStr2 + " are anagrams: " + areAnagrams(testStr1, testStr2));
}
}