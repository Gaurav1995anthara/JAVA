package august;

public class Find_differnce {

	public static char diff(String a, String b) {
		
		int total = 0;
		
		for(int i=0;i<b.length();i++) {
			
			total += b.charAt(i);
		}
		
		for(int j=0;j<a.length();j++) {
			
			total -= a.charAt(j);
		}
		
		return (char) total;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcd";
		String b = "abcde";
		
		char c = diff(a,b);
		System.out.println(c);
	}

}
