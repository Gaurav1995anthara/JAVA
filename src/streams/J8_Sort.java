package streams;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class J8_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> ar = Arrays.asList(11, 2, 13, 41, 5);
		
		List<Integer> it = ar.stream().sorted().collect(Collectors.toList());
		System.out.println(it);
		
		List<Integer> it1 = ar.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(it1);
		
	}

}
