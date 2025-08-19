package j8_consumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class J8_Accept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// consumer dosen't take any return type
		
		List<String> ar = List.of("gv","rv","sv");
		
		Consumer<String> con = i -> System.out.println(i.toUpperCase());
		
		ar.forEach(con);
		
	//	ar.stream().forEach(i -> System.out.println(i.toUpperCase()));
		
		//
		
		List<String> ar1 = List.of("svv","rvv","gvv","aa");
		List<String> ar2 = new ArrayList<String>();
	/*	
		Consumer<String> con1 = j -> ar2.add(j.toUpperCase());
		
		ar1.forEach(con1);
		System.out.println(ar2);
		
	*/	
		ar1.stream().sorted().forEach(j -> ar2.add(j.toUpperCase()));
		System.out.println(ar2);
		
		
		
		
	}

}
