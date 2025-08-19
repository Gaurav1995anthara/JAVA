package streams;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class J8_ForEach {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> ar = Arrays.asList(1,2,3,4,5);
		ar.stream().forEach(i->System.out.println(i));
		
		HashMap<String,Integer> hm = new HashMap<String,Integer>();
		hm.put("gv", 11);
		hm.put("av", 10);
		hm.put("sv", 20);
		hm.put("kv", 30);
		
		hm.entrySet().stream().forEach((k)-> System.out.println( k.getKey() + "-- " + k.getValue()));
		// or
		hm.entrySet().stream().forEach(k1 -> System.out.println(k1));
	}

}
