package stringPrograms;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Palendrome_using_J8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "pradarp";
		System.out.println(a.length() +"--->"+ a.length()/2);
		String ans = a.replaceAll("\\s+", "").toLowerCase();
		
		boolean res = IntStream.range(0, ans.length()/2).noneMatch(x -> ans.charAt(x) != ans.charAt(ans.length()-x-1));
		
		if(res) {
			System.out.println("palendrome");
		}else {
			System.out.println("not palendrome");
		}

	}

}
