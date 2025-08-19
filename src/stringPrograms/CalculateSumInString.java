package stringPrograms;

public class CalculateSumInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau678rav4j    he9l0l0l8";
		char c[] = a.toCharArray();
		int sum = 0;
		for(int i=0;i<c.length;i++) {
			
			if(Character.isDigit(c[i])) {
				sum = sum + Integer.parseInt(String.valueOf(c[i]));
			}
		}
		
		System.out.println(sum);
		
	}

}
