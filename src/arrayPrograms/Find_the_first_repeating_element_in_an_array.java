package arrayPrograms;

import java.util.HashMap;
import java.util.Map;

public class Find_the_first_repeating_element_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 6, 6, 3, 3, 2};
		
		HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
		
		for(Integer i: a) {
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		for( Map.Entry<Integer, Integer> entry : hm.entrySet())
		{
			if(entry.getValue()>1) {
				System.out.println(entry.getKey() + "-----" + entry.getValue());
				break;
			}
		}
	}

}
