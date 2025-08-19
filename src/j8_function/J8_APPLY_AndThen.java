package j8_function;

import java.util.function.Function;

public class J8_APPLY_AndThen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Function<String,String> upper = i -> i.toLowerCase(); 
		
		// check if string is null, if not null convert to uppercase
		
		
		
		Function<String,String> func = s -> s == null ? "eneter valid" : s;
		Function<String, String> result = func.andThen(upper);
		
		String ans = result.apply("GAURAV");
		
		System.out.println(ans);
				
	}

}
