package stringPrograms;

import java.util.regex.Pattern;

public class Remove_Special_Characters_from_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "  ga7u@r))av7    va*r^m34a!    ";
		a = a.trim();
		a = a.replaceAll("\\s+", " ");
		String ans = "";
		char c[] = a.toCharArray();
		
		for(int i=0;i<c.length;i++) {
			
			if(Character.isLetter(c[i]) || Character.isWhitespace(c[i])) {
				ans = ans + c[i];
			}
		}
		
		System.out.println(ans);
		
		
		
		
		
	}

}
