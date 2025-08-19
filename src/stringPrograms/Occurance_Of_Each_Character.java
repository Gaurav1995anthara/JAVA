package stringPrograms;

import java.util.HashMap;
import java.util.Map;

public class Occurance_Of_Each_Character {

	public static void occur(String a) {
		a = a.replaceAll(" ", "");
		char c[] = a.toCharArray();
		
		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		
		for(Character p:c) {
			
			if(!hm.containsKey(p)) {
				hm.put(p,1);
			}else {
				hm.put(p, hm.get(p)+1);
			}
		}
		
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			
			System.out.println(entry.getKey() + "--->" + entry.getValue());
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		occur(a);
	}

}
