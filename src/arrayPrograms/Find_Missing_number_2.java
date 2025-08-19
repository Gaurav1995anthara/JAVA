package arrayPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Find_Missing_number_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1,2,4,5,7,8,3 };
		Set<Integer> tr = new TreeSet<Integer>();
		
		for(int i=0;i<arr.length;i++) {
			
			if(!tr.contains(arr[i])) {
				tr.add(arr[i]);
			}
		}
		
		
		System.out.println(tr);
		
	}

}
