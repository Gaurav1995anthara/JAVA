package j8_predicate;

import java.util.Arrays;
import java.util.List;

public class J8_Example_P {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// inside filter we are using predicate

       // inside forEach we are using consumer

		List<Integer> ar = Arrays.asList(1, 2, 3, 4, 5);
		ar.stream().filter(i -> i % 2 == 0).forEach(t -> System.out.println("print even " + t));
	}

}
