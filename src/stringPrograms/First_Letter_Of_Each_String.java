package stringPrograms;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class First_Letter_Of_Each_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "gaurav is running";
		/*
		String result = "";
		String b[] = a.split("\\s+");
		
		for(String ans : b) {
			char c = ans.charAt(0);
			result = result + c;
		}

		System.out.println(result);
		*/
		
		String inputString = "hello world example";

        // Define the pattern for matching the last letter of each word
        Pattern pattern = Pattern.compile("\\b(\\w)");

        // Create a matcher with the input string
        Matcher matcher = pattern.matcher(inputString);

        // Find and print the last letter of each word
        while (matcher.find()) {
            System.out.print(matcher.group(1));
	}
	}
}
