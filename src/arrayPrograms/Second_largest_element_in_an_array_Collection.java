package arrayPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Second_largest_element_in_an_array_Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {45, 51, 28, 75, 49, 42};
	
		/* Method 1
		TreeSet<Integer> tr = new TreeSet<Integer>();
		for(Integer i  :a) {
			if(!tr.contains(i)) {
				tr.add(i);
			}
		}
		ArrayList<Integer> arr = new ArrayList<Integer>(tr);
		int result = arr.size()-2;
		
		System.out.println(arr.get(result));
		*/
		
		
		//Method 2
		
		List<Integer> list = new ArrayList<Integer>(Arrays.asList(a));
		
		Collections.sort(list, Collections.reverseOrder());
		
		System.out.println(list.get(1));
	}

}
