package stringPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Print_Only_Duplicate_Characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is running";
		a = a.replaceAll(" ", "");
		char c[] = a.toCharArray();
		
		
		HashMap<Character,Integer> mp = new HashMap<Character,Integer>();
		
		
		for(Character i : c) {
			
			if(!mp.containsKey(i)) {
				mp.put(i, 1);
			}else {
				mp.put(i, mp.get(i)+1);
			}
		}
		
	
		
		for(Map.Entry<Character, Integer> entry : mp.entrySet()) {
			
			if(entry.getValue() > 1) {
				System.out.println(entry.getKey() + "--->" + entry.getValue());
			}
		}
		}
	

}
