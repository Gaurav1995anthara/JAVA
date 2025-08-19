package collections;

import java.util.ArrayList;
import java.util.ListIterator;

public class ArrayDQ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	ArrayList<Integer> aa = new ArrayList<Integer>();
	aa.add(1);
	aa.add(2);
	aa.add(3);
	aa.add(4);
	
	ListIterator<Integer> it = aa.listIterator();
	
	while(it.hasNext()) {
		
		int ans = it.next();
		
		it.add(3000);
		System.out.println(ans);
	}
	
	
	System.out.println(aa);
	}

}
