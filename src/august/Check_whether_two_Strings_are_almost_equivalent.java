package august;

import java.util.HashMap;
import java.util.Map;

public class Check_whether_two_Strings_are_almost_equivalent {

	public static boolean check(String a,String b) {
		
		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		HashMap<Character,Integer> hm1 = new HashMap<Character,Integer>();
		
		for(int i=0;i<a.length();i++) {
			
			if(!hm.containsKey(a.charAt(i))) {
				hm.put(a.charAt(i), 1);
			}else {
				hm.put(a.charAt(i), hm.get(a.charAt(i))+1);
			}
		}
		

		for(int j=0;j<a.length();j++) {
			
			if(!hm1.containsKey(b.charAt(j))) {
				hm1.put(b.charAt(j), 1);
			}else {
				hm1.put(b.charAt(j), hm1.get(b.charAt(j))+1);
			}
		}
		
		
		for (char c : hm.keySet()) {
            int count1 = hm.getOrDefault(c, 0);
            int count2 = hm1.getOrDefault(c, 0);
            if (Math.abs(count1 - count2) > 3) {
                return false;
            }
        }

        // Handle any characters in word2 that weren't in word1
        for (char c : hm1.keySet()) {
            if (!hm.containsKey(c)) {
                if (hm1.get(c) > 3) {
                    return false;
                }
            }
        }

        return true;
    }
		
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcdeef";  //"aaaa";   //"abcdeef";
		String b = "abaaacc";  //"bccb";  //"abaaacc";
		
		boolean ans = check(a,b);
		System.out.println(ans);
	}

}
