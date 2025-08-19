package j8_predicate;

import java.util.HashMap;
import java.util.function.Predicate;

public class J8_Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String,Integer> hm = new HashMap<String,Integer>();
		
		hm.put("gaurav", 10);
		hm.put("gv", 200);
		hm.put("ravi", 99);
		
		
		Predicate<HashMap<String,Integer>> res = hm1 -> hm1.get("gv") > 1000;
		
		if(res.test(hm)) {
			System.out.println("yes");
			
		}else {
			System.out.println("no");
		}
	}

}
