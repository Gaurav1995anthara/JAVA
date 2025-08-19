package j8_function;

import java.util.function.Function;

public class J8_APPLY {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<Integer,Integer> halfvalue = (i) -> {
			int res = i/2;
			return res;
		};
		
		System.out.println(halfvalue.apply(10));
		
		
		Function<String,String> toup = (s) -> {
			String result = s.toUpperCase();
			return result;		
		};
		
		System.out.println(toup.apply("gaurav"));
	}

}
