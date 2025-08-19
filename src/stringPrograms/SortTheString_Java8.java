package stringPrograms;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SortTheString_Java8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gauravbkc";
		
		String ans = a.chars().mapToObj(c -> String.valueOf((char) c)).sorted().collect(Collectors.joining());
		System.out.println(ans);
	}

}
