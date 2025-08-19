package arrayPrograms;

import java.util.Arrays;
import java.util.HashSet;

public class Intersection_of_two_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer[] i1 = {1, 2, 3, 4, 5, 4};
		Integer[] i2 = {3, 4, 5, 6, 7, 4};
		
		HashSet<Integer> hm1 = new HashSet<Integer>(Arrays.asList(i1));
		HashSet<Integer> hm2 = new HashSet<Integer>(Arrays.asList(i2));
		
		hm1.retainAll(hm2);
		
		System.out.println(hm1);
		
  
	}

}
