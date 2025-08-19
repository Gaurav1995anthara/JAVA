package arrayPrograms;

import java.util.HashMap;
import java.util.Map;

public class Find_first_non_repeating_element_in_a_given_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {9, 4, 9, 6, 7, 4};
		
		HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
		
		for(Integer i: a) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		for(Map.Entry<Integer, Integer> entry : hm.entrySet()) {
			
			if(entry.getValue() == 1) {
				System.out.println(entry.getKey());
				break;
			}
		}
	}

}
