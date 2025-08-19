package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Find_all_pairs_of_elements_in_an_integer_array_whose_sum_is_equal_to_given_number {

	
	 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		int a[] = {4, 6, 5, -10, 8, 5, 20};
		int sum = 10;
		
		for(int i=0;i<a.length-1;i++) {
			
			for(int j=i+1;j<a.length;j++) {
			
			if(a[i] + a[j] == sum) {
				
				System.out.println(a[i] + "+" + a[j]);
			}
		}
		}
	}
	*/
		 int[] arr = { 2, 4, 3, 5, 7, 5, 8, 9, 1, 6 };
	        int targetSum = 7;
	        
	        HashMap<Integer,Integer> hm = new HashMap<Integer,Integer>();
	        List<List<Integer>> pairs = new ArrayList<>();
	        
	        for(int i : arr) {
	        	
	        	int con = targetSum - i;
	        	if(hm.containsKey(con) && hm.get(con) > 0) {
	        		
	        		pairs.add(Arrays.asList(i,con));
	        		hm.put(con, hm.get(con)-1);
	        		
	        	}else {
	        		hm.put(i, hm.getOrDefault(i, 0)+1);
	        	}
	        	
	        	
	        }
	        
	        System.out.println("Pairs with sum " + targetSum + ":");
	        for (List<Integer> pair : pairs) {
	            System.out.println(pair);
	        }
	       
	        
	        
	        
	        
	}

}
