package stringPrograms;

import java.util.Arrays;
import java.util.stream.Collectors;

public class String_reverse_j8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		
		String ans = Arrays.asList(st)
		.stream().map(s -> new StringBuffer(s).reverse())
		.collect(Collectors.joining(" "));
		
		System.out.println(ans);
	}

}
