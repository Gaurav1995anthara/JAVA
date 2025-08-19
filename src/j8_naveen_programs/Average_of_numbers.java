package j8_naveen_programs;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class Average_of_numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> it = Arrays.asList(2,4,5,7,8,9);
		
		OptionalDouble op = it.stream().mapToDouble(e -> e).average();
		System.out.println(op.getAsDouble());
	}

}
