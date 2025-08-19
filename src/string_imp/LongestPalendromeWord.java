package string_imp;

public class LongestPalendromeWord {

	public static String longestPalendrome(String s) {
		
		String b[] = s.split("\\s+");
		String longestPalindromicWord = "";
		
		for(String i : b) {
			
			if(ispal(i) && i.length() > longestPalindromicWord.length()) {
				
				longestPalindromicWord = i;
			}
		}
		
		return longestPalindromicWord;
       
	}
	
	
	public static boolean ispal(String b) {
		
		int left = 0;
		int right = b.length()-1;
		
		while(left < right)
		{
		if(Character.toLowerCase(b.charAt(left)) != Character.toLowerCase(b.charAt(right))) {
			return false;
		}
			left++;
			right--;
		}
			return true;
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Madam Arora teaches malayalam";
		String longestword = longestPalendrome(s);
		System.out.println(longestword);
	}

}
