package testing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class Copy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String,String> it = new HashMap<String,String>();
		it.put("Anv","pg");
		it.put("gv", "home");
		it.put("Anv111","");
		it.put("all", "office");
		it.put("", "null value");
		String result = "";
		
		for( Map.Entry<String,String> entry  : it.entrySet()) {
			
			// System.out.println(entry.toString());
			String temp = entry.toString();
            temp += ",";
            result += temp;
		}
		
		   result = result.replace(",", "\';").replace("}", "\';}").replace("=", "=\'").replace("}\'", "}").replace("=\'{", "={");
		   System.out.println(result);
		
		
		
	
		
		
	}

}
