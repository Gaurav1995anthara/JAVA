package stringPrograms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Find_Method_in_java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//check whether it contains specila character and in which index
		String a = "gaur&av var*ma!";
		
		Pattern pt = Pattern.compile("[@$%^&*!]");
		Matcher match = pt.matcher(a);
		
		while(match.find()) {
			System.out.println(match.start());
		}
		
	}

}
