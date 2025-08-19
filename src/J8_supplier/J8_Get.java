package J8_supplier;

import java.time.LocalDateTime;
import java.util.function.Supplier;

public class J8_Get {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// dosen't take any input parameter
		// returns one output parameter
		
		Supplier<LocalDateTime> dt = () -> LocalDateTime.now();
		
		System.out.println(dt.get());
	}

}
