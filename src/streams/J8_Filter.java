package streams;

import java.util.ArrayList;
import java.util.HashMap;

public class J8_Filter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> ar = new ArrayList<String>();
		ar.add("gv");
		ar.add("rv");
		ar.add("kv");
		ar.add("pl");

		ar.stream().filter(i -> i.contains("rv")).forEach(j -> System.out.println(j));

		HashMap<String, Integer> hm = new HashMap<String, Integer>();
		hm.put("gv", 11);
		hm.put("av", 10);
		hm.put("sv", 20);
		hm.put("kv", 30);

		hm.entrySet().stream().filter(p -> p.getKey() == "sv").forEach(j -> System.out.println(j.getValue()));
	}

}
