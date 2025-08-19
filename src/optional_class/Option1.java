package optional_class;

import java.util.Optional;

public class Option1 {

	public static Optional<String> uppercase() {
		
		Optional<String> value = Optional.of("gaurav");
		return value;
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Optional<String> name = uppercase();
		if(name.isPresent()) {
		String name1 = 	name.get().toUpperCase();
		System.out.println(name1);
		}else {
			System.out.println("value is not available");
		}
		
	
		
	}

}
