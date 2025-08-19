package august;

import java.util.HashMap;

public class Word_Pattern_aug5th {

	public static boolean match(String pattern, String data) {
		
		String[] c = data.split(" ");
		
		if(pattern.length()!=c.length) {
			return false;
		}
		
		HashMap<Character,String> hm = new HashMap<Character,String>();
		
		for(int i=0;i<pattern.length();i++) {
			
			if(hm.containsKey(pattern.charAt(i))) {
				if(!c[i].equals(hm.get(pattern.charAt(i)))) {
					return false;
				}
			}else {
				if(hm.containsValue(c[i])) {
					return false;
				}else {
					hm.put(pattern.charAt(i), c[i]);
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String pattern = "abba";
		String data = "dog cat cat dog";
		boolean ans = match(pattern,data);
		System.out.println(ans);
	}

}
