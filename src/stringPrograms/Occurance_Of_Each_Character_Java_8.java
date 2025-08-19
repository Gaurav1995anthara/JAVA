package stringPrograms;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Occurance_Of_Each_Character_Java_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is runningz";
		a = a.replaceAll(" ", "");
		/*
		a = a.replaceAll(" ", "");
		char c[] = a.toCharArray();
		
		ArrayList<Character> ar = new ArrayList<Character>();
		
		for(Character cr : c) {
			
			ar.add(cr);
			
		}
		
		List<Character> res= ar.stream().filter(x -> Collections.frequency(ar, x)>= 2).collect(Collectors.toList());
		
		System.out.println(res);
		*/
		Map<Character, Long> charFrequency =
				a.chars()
				.mapToObj(c -> (char) c)
				
		       // Stream<Character>
		        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		
		System.out.println(charFrequency);
	}

}
