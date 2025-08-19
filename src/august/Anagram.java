package august;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "peed";
		String b = "keep";
		
		if(a.length()!=b.length()) {
			System.out.println("Not an anagram");
		}else {
		char[] c = a.toCharArray();
		char[] d = b.toCharArray();
		
		Arrays.sort(c);
		Arrays.sort(d);
		
		if(Arrays.equals(c, d)) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
		
		}
	}

}
