package stringPrograms;

public class Check_whether_string_is_Palindrome {

	public static boolean pal(String a ) {
		
		String ans = a.replaceAll("\\s+", "").toLowerCase();
		
		int i =0;
		int j = a.length()-1;
		
		while(i<j) {
			
			if(ans.charAt(i)!= ans.charAt(j)) {
				return false;
				
			}
			
			i++;
			j--;
		}
		
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "PRadarj";
		boolean result = pal(a);
		if(result == true) {
			System.out.println("Palendrome");
		}else {
			System.out.println("not a Palendrome");
		}
	}

}
