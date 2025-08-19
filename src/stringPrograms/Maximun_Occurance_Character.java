package stringPrograms;

import java.util.HashMap;
import java.util.Map;

public class Maximun_Occurance_Character {

	public static void occur(String a) {
		a = a.replaceAll(" ", "");
		char c[] = a.toCharArray();
		int max = 1;
		Character character = null;
		HashMap<Character,Integer> hm = new HashMap<Character,Integer>();
		
		for(Character p:c) {
			
			if(!hm.containsKey(p)) {
				hm.put(p,1);
			}else {
				hm.put(p, hm.get(p)+1);
			}
		}
		
		for(Map.Entry<Character, Integer> entry : hm.entrySet()) {
			
			if(entry.getValue() > max) {
				max = entry.getValue();
				character = entry.getKey();
			
			}
		}
		
		System.out.println(character +"--->" +max);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		occur(a);
	}

}
