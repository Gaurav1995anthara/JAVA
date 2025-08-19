package stringPrograms;

public class SwapTwoCharactersInAString {

	public static String swap(String a) {
		
		char c[] = a.toCharArray();
		char temp;
		
		for(int i=0;i<c.length-1;i+=2) {
			
			temp = c[i];
			c[i] = c[i+1];
			c[i+1] = temp;
			
					
		}
		
	//	System.out.println(String.valueOf(c));
		return new String(c);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String a = "gauravz";
		String ans= swap(a);
		System.out.println(ans);
		
	}

}
