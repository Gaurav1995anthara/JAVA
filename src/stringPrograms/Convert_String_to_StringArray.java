package stringPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Convert_String_to_StringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*
		List<String> s = new ArrayList<String>();
		s.add("hello");
		s.add("hi");
		s.add("how");
		
		String[] b = new String[s.size()];
		
		s.toArray(b);
		
		System.out.println("String array : "
                + Arrays.toString(b));
		
		for(String ans : b) {
			System.out.println(ans);
		}
		
		*/
		
		String aa = "gaurav is running";
		Pattern ptr = Pattern.compile("\\s+");
		String ar[] = ptr.split(aa);
		System.out.println(Arrays.toString(ar));
		
	}

}
