package testing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Ttsting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	ArrayList<Integer> ar = new ArrayList<Integer>();
	ar.add(10);
	ar.add(20);
	ar.add(30);
	ar.add(40);
	ar.add(50);
	ar.add(60);
	
	Iterator<Integer> itr = ar.iterator();
	while(itr.hasNext()) {
		int ans = itr.next();
		
		itr.remove();
		
		System.out.println(ans);
	}
	
	HashSet<Integer> hs = new HashSet<Integer>();
	hs.add(1);
	hs.add(3);
	hs.add(5);
	
	LinkedHashSet<Integer> ln = new LinkedHashSet<Integer>();
	ln.add(5);
	ln.add(10);
	
	
	TreeSet<Integer> tr = new TreeSet<Integer>();
	tr.add(10);
	tr.add(5);
	
	
	//---------------------
	
	HashSet<Integer> h = new HashSet<Integer>();
	//private static final Object PRESENT = new Object();
	HashMap map = new HashMap();
	
	h.add(10);
	
	//return map.put(10, PRESENT) == null;
	
	h.remove(10);
//	return map.remove(10) == PRESENT;
	
	HashMap<Integer,Integer> hms = new HashMap<Integer,Integer>();
	hms.put(10, 50);
	hms.put(10, 200);
	
	System.out.println(hms);
	
	
	}

}
