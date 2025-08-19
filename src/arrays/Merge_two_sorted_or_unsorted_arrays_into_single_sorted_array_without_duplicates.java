package arrays;

import java.util.Arrays;
import java.util.HashSet;

public class Merge_two_sorted_or_unsorted_arrays_into_single_sorted_array_without_duplicates {
	
	public static HashSet<Integer> merge(int[]...arrays) {
		
		HashSet<Integer> hs = new HashSet<Integer>();
		
		for(int[] i : arrays) {
			
			for(int j : i) {
				
				if(!hs.contains(j)) {
					hs.add(j);
				}
			}
		}
		
		return hs;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] arrayA = new int[] {7, -5, 3, 8, -4, 11, -19, 21};
         
	     int[] arrayB = new int[] {6, 13, -7, 0, 11, -4, 3, -5};
	     
	     
	     Merge_two_sorted_or_unsorted_arrays_into_single_sorted_array_without_duplicates sort = new Merge_two_sorted_or_unsorted_arrays_into_single_sorted_array_without_duplicates();
	     
	     HashSet<Integer> hs = sort.merge(arrayA,arrayB);
	     
	    int[] result = hs.stream().mapToInt(Integer::intValue).toArray();
	    
	    Arrays.sort(result);
	    
	    System.out.println(Arrays.toString(result));
	   
	}

}
