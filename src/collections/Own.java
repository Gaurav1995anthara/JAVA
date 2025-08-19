package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class Own {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(1);
	        list.add(2);
	        list.add(3);
	        list.add(4);

	        Iterator<Integer> iterator = list.iterator();
	        while (iterator.hasNext()) {
	            Integer value = iterator.next();
	            System.out.println(value);

	            // Modifying the list while iterating
	            if (value == 2) {
	              //  list.add(4); // This will throw ConcurrentModificationException
	            	iterator.remove();
	            }
	        }
	        
	        System.out.println(list);
	}

}
