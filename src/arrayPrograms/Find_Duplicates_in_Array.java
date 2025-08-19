package arrayPrograms;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Find_Duplicates_in_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 6, 3, 5, 3};
		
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
			}
		}
	}

}
