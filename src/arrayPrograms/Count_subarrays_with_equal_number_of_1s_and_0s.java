package arrayPrograms;

import java.util.HashMap;
import java.util.Map;

public class Count_subarrays_with_equal_number_of_1s_and_0s {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int arr[] = { 1, 0, 0, 1, 0, 1, 1 };
		  int count = 0;
	        int diffCount = 0;
	        HashMap<Integer, Integer> map = new HashMap<>();
	        
	        map.put(0, 1); // Initialize map with 0 as key and 1 as value
	        
	        for (int num : arr) {
	            if (num == 1)
	                diffCount++;
	            else
	                diffCount--;
	            
	            if (map.containsKey(diffCount))
	                count = count + map.get(diffCount);
	            
	            map.put(diffCount, map.getOrDefault(diffCount, 0) + 1);
	        }
	        
	        System.out.println(count);
	}

}
