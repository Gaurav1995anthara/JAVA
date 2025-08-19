package stringPrograms;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;

public class Reverse_Position_of_word_j8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		
		String ans = Arrays.asList(st.split("\\s+"))
		.stream().sorted(Collections.reverseOrder())
		.collect(Collectors.joining(" "));
		
		System.out.println(ans);
	}

}
