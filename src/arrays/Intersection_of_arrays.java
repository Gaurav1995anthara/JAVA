package arrays;

import java.util.Arrays;
import java.util.HashSet;

public class Intersection_of_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] arr1 = { 1, 2, 3, 4, 5 };
	     int[] arr2 = { 3, 4, 5, 6, 7 };
	        
	        HashSet<Integer> hm = new HashSet<Integer>();
	        HashSet<Integer> hm2 = new HashSet<Integer>();
	        
	        
	        for(int i : arr1) {
	        	hm.add(i);
	        }
	        
	        for(int j : arr2) {
	        	
	        	if(hm.contains(j)) {
	        		hm2.add(j);
	        	}
	        }
	        
	       // System.out.println(hm2);
	        
	        int result[] = hm2.stream().mapToInt(Integer::intValue).toArray();
	        
	        System.out.println(Arrays.toString(result));
	}

}
