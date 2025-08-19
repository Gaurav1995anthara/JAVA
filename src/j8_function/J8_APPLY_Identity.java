package j8_function;

import java.util.function.Function;

public class J8_APPLY_Identity {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Function<Integer,Integer> halfvalue = Function.identity();
		
		Integer ans = halfvalue.apply(100);
		System.out.println(ans);
	}

}
