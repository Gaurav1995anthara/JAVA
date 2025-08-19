package august;

public class Longest_common_prefix_anyWhere_in_string {

	 public static String longestCommonSubstring(String[] strs) {
	        if (strs == null || strs.length == 0) return "";

	        // Start with the shortest string as the reference
	        String reference = strs[0];
	        for (String str : strs) {
	            if (str.length() < reference.length()) {
	                reference = str;
	            }
	        }

	        String longestCommonSubstring = "";

	        // Check all substrings of the reference string
	        for (int i = 0; i < reference.length(); i++) {
	            for (int j = i + 1; j <= reference.length(); j++) {
	                String substring = reference.substring(i, j);
	                if (isCommonSubstring(strs, substring) && substring.length() > longestCommonSubstring.length()) {
	                    longestCommonSubstring = substring;
	                }
	            }
	        }

	        return longestCommonSubstring;
	    }

	    private static boolean isCommonSubstring(String[] strs, String substring) {
	        for (String str : strs) {
	            if (!str.contains(substring)) {
	                return false;
	            }
	        }
	        return true;
	    }
	    
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  String[] input = {"dogcar", "racecair", "car"};
	        String result = longestCommonSubstring(input);
	        System.out.println("Longest Common Substring: " + result);
	}

}
