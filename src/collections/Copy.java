package collections;

import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class Copy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		CopyOnWriteArrayList<Integer> aa = new CopyOnWriteArrayList<Integer>();
		aa.add(1);
		aa.add(2);
		aa.add(3);
		aa.add(4);
		
		ListIterator<Integer> it = aa.listIterator();
		
		while(it.hasNext()) {
			
			int ans = it.next();
			aa.add(200);
			System.out.println(ans);
		}
		
		
		System.out.println(aa);
		
		
	}

}
