package string_imp;

public class Palendrome_or_not {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "A man, a plan, a canal: Panama";
		s = s.replaceAll("[,:' ']", "");
		char c[] = s.toCharArray();
		
		String b = "";
		
		for(int i=c.length-1;i>=0;i--) {
			b = b + c[i];
		}
		
		if(s.equalsIgnoreCase(b)) {
			System.out.println("String is Palendrome");
		}else {
			System.out.println("String is not Palendrome");
		}
	}

}
