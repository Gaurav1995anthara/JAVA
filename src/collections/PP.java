package collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class PP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 ArrayList<String> list = new ArrayList<>();
	        list.add("A");
	        list.add("B");
	        list.add("C");

	        
	        Iterator<String> list1 = list.iterator();
	        
	        
	        // Create an iterator
	        ListIterator<String> iterator = list.listIterator();

	        // Modify the list after the iterator is created
	        iterator.add("KSKSKS");

	        // Use the iterator to print elements
	        while (iterator.hasNext()) {
	            System.out.println(iterator.next());
	        }
	        
	        System.out.println(list);
	}

}
