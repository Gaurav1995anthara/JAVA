package strings;

import java.util.ArrayList;
import java.util.List;

public class PalendromePartition {

	 public static List<List<String>> partition(String s) {
	        List<List<String>> result = new ArrayList<>();
	        backtrack(s, 0, new ArrayList<>(), result);
	        return result;
	    }

	    private static void backtrack(String s, int start, List<String> currentList, List<List<String>> result) {
	        if (start == s.length()) {
	            result.add(new ArrayList<>(currentList));
	            return;
	        }

	        for (int end = start; end < s.length(); end++) {
	            if (isPalindrome(s, start, end)) {
	                currentList.add(s.substring(start, end + 1));
	                backtrack(s, end + 1, currentList, result);
	                currentList.remove(currentList.size() - 1);
	            }
	        }
	    }

	    private static boolean isPalindrome(String s, int start, int end) {
	        while (start < end) {
	            if (s.charAt(start++) != s.charAt(end--)) {
	                return false;
	            }
	        }
	        return true;
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String s = "geek"; // Example input
	        List<List<String>> partitions = partition(s);
	        System.out.println(partitions);
	}

}
