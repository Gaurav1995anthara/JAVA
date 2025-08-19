package august;

import java.util.HashSet;

public class Longest_SubString_without_repeating_characters {

	public static String longestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }

        HashSet<Character> set = new HashSet<Character>();
        int maxLength = 0;
        int start = 0;
        int maxStart = 0;

        for (int i = 0; i < s.length(); i++) {
            while (set.contains(s.charAt(i))) {
                set.remove(s.charAt(start));
                start++;
            }
            set.add(s.charAt(i));
            if (i - start + 1 > maxLength) {
                maxLength = i - start + 1;
                maxStart = start;
            }
        }

        return s.substring(maxStart, maxStart + maxLength);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   String input = "pwwkew";
	        String result = longestSubstring(input);
	        System.out.println("Longest substring without repeating characters: " + result);
	        System.out.println("Length of longest substring: " + result.length());
		
	}

}
