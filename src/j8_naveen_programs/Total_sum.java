package j8_naveen_programs;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Total_sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> it = Arrays.asList(2,4,5,7,8,9);
		
		Optional<Integer> ans = it.stream().reduce((a,b)->a+b);
		
		System.out.println(ans.get());
	}

}
