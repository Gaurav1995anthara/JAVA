package stringPrograms;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class FirstNonRepeatingCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		String a = "leetltcode";
		
		
		char c[] = a.toCharArray();
		int counter = 1;
		LinkedHashMap<Character,Integer> mp = new LinkedHashMap<Character,Integer>();
		
		for(Character i : c) {
			
			if(!mp.containsKey(i)) {
				mp.put(i, 1);
			}else {
				mp.put(i, mp.get(i) +1);
			}
		}
		
		
		
		for(Map.Entry<Character, Integer> ans : mp.entrySet()) {
			
			if(ans.getValue() == 1) {
				
				System.out.println(ans.getKey() + "--->" + ans.getValue());
			
				break;
			}
			
		}
		
		

	}

}
