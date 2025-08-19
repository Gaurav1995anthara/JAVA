package stringPrograms;

public class String_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav is runnning";
		String rev = "";
		char c[] = a.toCharArray();
		
		for(char i : c) {
			rev = i + rev;
		}
		
		System.out.println(rev);
		
		
		//Method 2
		
		StringBuffer b = new StringBuffer(a);
		System.out.println(b.reverse());
		
		
	}

}
