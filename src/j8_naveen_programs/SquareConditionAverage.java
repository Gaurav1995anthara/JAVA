package j8_naveen_programs;

import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class SquareConditionAverage {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> it = Arrays.asList(2,4,5,7,8,9);
		
		// square of a number
		// only > 25
		// avg
		
		OptionalDouble d= it.stream().map(e -> e * e).filter(e -> e > 25).mapToDouble(e -> e).average();
		System.out.println(d.getAsDouble());
		
	}

}
