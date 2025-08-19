package sele;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class JpJ {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> aa = new ArrayList<String>();
		aa.add("gaurav");
		aa.add("dhari");
		aa.add("abhi");
		aa.add("bhuvan");
		
		Set<String> tr = new TreeSet<String>(aa);
		
		System.out.println(tr);
		
		if(aa.equals(tr)) {
			System.out.println("true");
		}else {
			System.out.println("false");
		}
	}

}
