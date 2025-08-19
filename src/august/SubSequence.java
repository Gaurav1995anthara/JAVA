package august;

public class SubSequence {

	public static boolean sub(String a, String b) {
		
		int i=0;
		int j=0;
		while(i < a.length() && j< b.length()) {
			
			if(a.charAt(i) == b.charAt(j)) {
				i++;
				j++;
			}else {
				j++;
			}
		}
		
		if(i == a.length()) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abc";
		String b = "ahbgdc";
		
		boolean ans = sub(a,b);
		System.out.println(ans);
	}

}
