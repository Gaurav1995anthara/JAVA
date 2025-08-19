package august;

import java.util.LinkedHashSet;

public class Reverse_only_vowels_in_string_aug5th {

	public static String reverseVowel(String a) {
		
		int len = a.length();
		char b[] = a.toCharArray();
		int start = 0;
		int end = len-1;
		
		LinkedHashSet<Character> hm = new LinkedHashSet<Character>();
		hm.add('a');
		hm.add('e');
		hm.add('i');
		hm.add('o');
		hm.add('u');
		hm.add('A');
		hm.add('E');
		hm.add('I');
		hm.add('O');
		hm.add('U');
		
		while(start < end) {
			
			if(!hm.contains(b[start])) {
				start++;
			}else if(!hm.contains(b[end])) {
				end--;
			}else {
				char temp = b[start];
				b[start] = b[end];
				b[end] = temp;
				start++;
				end--;
			}
		}
		
		return String.valueOf(b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "leetcode";
		String ans = reverseVowel(a);
		System.out.println(ans);
	}

}
