package arrays;

import java.util.HashSet;

public class Union_of_multiple_arrays {

	public static HashSet<Integer> union(int[]... arrays) {
		
		HashSet<Integer> hs = new HashSet<Integer>();
		
		for(int[] i : arrays) {
			
			for(int j : i) {
				
				hs.add(j);
			}
		}
		
		return hs;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] inputArray1 = {2, 3, 4, 7, 1};
        
        int[] inputArray2 = {4, 1, 3, 5};
          
        int[] inputArray3 = {3, 4, 6, 2, 1};
          
        int[] inputArray4 = {7, 9, 3, 1};
        
        Union_of_multiple_arrays u = new Union_of_multiple_arrays();
        
        HashSet<Integer> hs =u.union(inputArray1,inputArray2,inputArray3,inputArray4);
        
        System.out.println(hs);
	}
	
}
