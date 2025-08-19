package august;

import java.util.Arrays;

public class Palendrome_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "NiTin";
		char[] b = a.toCharArray();
		
		char temp;
		for(int i=0;i<b.length/2;i++) {
			
			temp = b[i];
			b[i] = b[b.length-i-1];
			b[b.length-i-1] = temp;		
		}
		
		if(String.valueOf(b).equalsIgnoreCase(a)) {
			System.out.println("Palendrome");
		}else {
			System.out.println("Not Palendrome");
		}
	}

}
