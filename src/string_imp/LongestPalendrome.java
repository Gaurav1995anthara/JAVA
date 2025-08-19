package string_imp;

import java.util.HashMap;
import java.util.Map;

public class LongestPalendrome {

	public static int palendrome(String s) {
		
		Map<Character,Integer> mp = new HashMap<Character,Integer>();
		
		for(char c : s.toCharArray()) {
			mp.put(c, mp.getOrDefault(c, 0)+1);
		}
		
		int len = 0;
		boolean odd = false;
		
		for(int count : mp.values()) {
			if(count %2 == 0) {
				len = len + count;
			}else {
				len = len + count -1;
				odd = true;
			}
		}
		
		if(odd) {
			len = len + 1;
		}
		
		return len;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String s = "abaacbbaaa"; 
		 int length = palendrome(s);
		 System.out.println(length);
	}

}

