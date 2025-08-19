package arrayPrograms;

import java.util.HashSet;

public class Find_the_first_repeating_element_in_an_array_using_HashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 6, 6, 3, 3, 2};
		
		HashSet<Integer> hs = new HashSet<Integer>();
		int min = -1;
		
		for(int i=a.length-1;i>=0;i--) {
			
			if(hs.contains(a[i])) {
				 min = i;
			}else {
				hs.add(a[i]);
			}
		}
		
		if(min!=-1) {
			System.out.println(a[min]);
		}
	}

}
