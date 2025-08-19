package arrays;

import java.util.LinkedHashSet;

public class Remove_duplicate_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 4, 1, 2, 5, 6, 3};
		
		LinkedHashSet<Integer> hs = new LinkedHashSet<Integer>();
		
		for(int i : a)
		if(!hs.contains(i)) {
			hs.add(i);
		}
		
		System.out.println(hs);
	}

}
