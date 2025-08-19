package august;

import java.util.Arrays;

public class Longest_common_prefix {

	public static String pref(String[] a) {
		
		Arrays.sort(a);
		System.out.println(Arrays.toString(a));
		String start = a[0];
		String end = a[a.length-1];
		int index = 0;
		
		while(index<start.length()) {
			
			if(start.charAt(index) == end.charAt(index)) {
				
				index++;
			}else {
				break;
			}
			
		}
		
		return index==0 ? "" : start.substring(0, index);
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a[] = {"flower","flow","flight"};
	//	String a[] = {"dogcar","racecar","car"};
		String ans = pref(a);
		
		System.out.println(ans);
	}

}
