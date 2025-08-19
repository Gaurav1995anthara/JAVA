package testing;

import java.util.ArrayList;
import java.util.Iterator;

public class Fails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> it = new ArrayList<Integer>();
		it.add(10);
		it.add(20);
		it.add(30);
		it.add(40);
		
		
		Iterator<Integer> itr = it.iterator();
		while(itr.hasNext()) {
			Integer ans = itr.next();
			
			if(ans == 20) {
				itr.remove();
			}
		}
		
		System.out.println(it);
	}

}
