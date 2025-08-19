package arrays;

public class Check_two_Strings_are_equal {

	public static boolean check(String a,String b) {
		
		int freq[] = new int[26];
		
		for(int i=0;i<a.length();i++) {
			
			freq[a.charAt(i) - 'a']++;
			freq[b.charAt(i) - 'a']--;
		}
		
		for(int i=0;i<freq.length;i++) {
			
			if(Math.abs(freq[i])>3) {
				return false;
			}
		}
		return true;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub


		String a = "abcdeef";  //"aaaa";   //"abcdeef";
		String b = "abaaacc";  //"bccb";  //"abaaacc";
		
		boolean ans = check(a,b);
		System.out.println(ans);
	}

}
