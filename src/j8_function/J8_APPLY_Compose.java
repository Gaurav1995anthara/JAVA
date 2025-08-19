package j8_function;

import java.util.function.Function;

public class J8_APPLY_Compose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		Function<String,String> upper = i -> i.toLowerCase(); 
		
		// check if string is null, if not null convert to uppercase
		
		
		// first it will execute upper method and then from it's result it will apply func method
		// opposite of andThen
		Function<String,String> func = s -> s == null ? "eneter valid" : s;
		String result = func.compose(upper).apply("GB");
		
		System.out.println(result);
		
		
		
	}

}
