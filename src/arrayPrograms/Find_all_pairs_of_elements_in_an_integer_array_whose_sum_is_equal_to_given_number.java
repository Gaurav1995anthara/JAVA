package arrayPrograms;

import java.util.HashMap;
import java.util.Map;

public class Find_all_pairs_of_elements_in_an_integer_array_whose_sum_is_equal_to_given_number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] array = {4, 6, 5, -10, 8, 5, 20};
	        int targetSum = 10;
	        HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
	        for(Integer i: array) {
	        	
	        	int res = targetSum - i;
	        	if(hm.containsKey(res)) {
	        		System.out.println(i + "," + res);
	        	}
	        	
	        	hm.put(i, res);
	        }

	       
	}

}
