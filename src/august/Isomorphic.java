package august;

import java.util.HashMap;

public class Isomorphic {

	public static boolean som(String a,String b) {
		
		HashMap<Character,Character> hm = new HashMap<Character,Character>();
		
		for(int i=0;i<a.length();i++) {
			
			if(hm.containsKey(a.charAt(i))) {
				
				if(hm.get(a.charAt(i))!=b.charAt(i)) {
					return false;
				}
				
			}else {
				
				if(hm.containsValue(b.charAt(i))) {
					return false;
				}else {
					hm.put(a.charAt(i), b.charAt(i));
				}
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "ajbbca";
		String b = "ppkkwp";
		
		boolean ans = som(a,b);
		System.out.println(ans);
		
	}

}
