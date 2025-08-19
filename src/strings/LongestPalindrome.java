package strings;

import java.util.HashMap;
import java.util.Map;

public class LongestPalindrome {

	public static int longestPalindrome(String s) {
        Map<Character, Integer> charCount = new HashMap<>();

        // Count the frequency of each character
        for (char c : s.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        int length = 0;
        boolean hasOddFrequency = false;

        // Calculate the length of the longest palindrome
        for (int count : charCount.values()) {
            if (count % 2 == 0) {
                length = length + count; // Add even frequencies
            } else {
                length = length + count - 1; // Add the even part of odd frequencies
                hasOddFrequency = true; // There is at least one character with an odd frequency
            }
        }

        // Add one more character if there was any character with an odd frequency
        if (hasOddFrequency) {
            length = length + 1;
        }

        return length;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String s = "abaacbbaaa"; // Example input
	        int length = longestPalindrome(s);
	        System.out.println("Length of the longest palindrome: " + length);
	}

}
