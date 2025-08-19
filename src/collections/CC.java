package collections;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
	        list.add("A");
	        list.add("B");
	        list.add("C");

	        // Create an iterator
	        Iterator<String> iterator = list.iterator();

	        // Modify the list after the iterator is created
	        list.add("DD");
	        list.remove("A");

	        // Use the iterator to print elements
	        while (iterator.hasNext()) {
	            System.out.println(iterator.next());
	        }
	}

}
