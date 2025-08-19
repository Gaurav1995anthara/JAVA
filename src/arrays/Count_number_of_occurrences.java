package arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Count_number_of_occurrences {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] =  {1, 2, 2, 2, 2, 3, 4, 7 ,8 ,8 };
		
		HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
		
		for(int i : a) {
			
			if(!hm.containsKey(i)) {
				hm.put(i, 1);
			}else {
				hm.put(i, hm.get(i)+1);
			}
		}
		
		for( Map.Entry<Integer, Integer> entry : hm.entrySet())
		{
			System.out.println(entry.getKey() + "----->" + entry.getValue());
		}
		
	}

}
