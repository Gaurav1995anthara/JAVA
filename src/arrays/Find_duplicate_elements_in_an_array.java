package arrays;

import java.util.LinkedHashMap;
import java.util.Map;

public class Find_duplicate_elements_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 6, 6, 3, 3, 2};
		
		LinkedHashMap<Integer,Integer> lhm = new LinkedHashMap<Integer,Integer>();
		
		for(int i : a) {
			
			if(!lhm.containsKey(i)) {
				lhm.put(i, 1);
			}else {
				lhm.put(i, lhm.get(i)+1);
			}
		}
		
		for( Map.Entry<Integer,Integer> entry : lhm.entrySet()) {
			
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + "---->  " + entry.getValue());
			}
		}
		
		
	}

}
