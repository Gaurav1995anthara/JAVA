package august;

import java.util.LinkedHashMap;

public class Find_Unique_Character_and_print_index_aug5th {

	public static int findUnique(String a) {
	
		LinkedHashMap<Character,Integer> hm = new LinkedHashMap<Character,Integer>();
		for(int i=0;i<a.length();i++) {
			char b = a.charAt(i);
			hm.put(b, hm.getOrDefault(b, 0)+1);
		}
		
		for(int i=0;i<a.length();i++) {
			if(hm.get(a.charAt(i)) == 1 ){
				return i;
			}
		}
		return -1;		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String a = "lolooveleetcode";
	     int ans = findUnique(a);
	     System.out.println(ans);
	}

}
