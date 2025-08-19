package streams;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class J8_SortMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String, Integer> hm = new HashMap<String, Integer>();
		hm.put("gv", 11);
		hm.put("av", 10);
		hm.put("sv", 20);
		hm.put("kv", 30);
		
		List<Entry<String, Integer>> ls = new ArrayList<>(hm.entrySet());
		Collections.sort(ls,(o1,o2)->o1.getKey().compareTo(o2.getKey()));
		
		for(Entry<String, Integer> i : ls) {
			System.out.println(i.getKey() +"--- " + i.getValue());
		}
		
		
		
		//using streams
		
		hm.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
	}

}
