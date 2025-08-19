package stringPrograms;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Reverse_each_word_using_j8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		
		String result = Arrays.asList(st.split("\\s+")).stream().map(s -> new StringBuilder(s).reverse())
		.collect(Collectors.joining(" "));
		
		System.out.println(result);
		
		
		
		
	}

}
