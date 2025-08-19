package j8_consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class J8_Example_C {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Consumer<Integer> cs = (i) -> {
			System.out.println("print  : " + i);
		};

		// cs.accept(10);

		List<Integer> ar = Arrays.asList(1, 2, 3, 4, 5);

		ar.stream().forEach(cs);
	}

}
