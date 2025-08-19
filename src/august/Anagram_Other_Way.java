package august;

public class Anagram_Other_Way {

	public static boolean anagram(String a, String b) {
		
		if(a.length()!=b.length()) {
			return false;
		}else {
			
			int count[] = new int[26];
			for(int i=0;i<a.length();i++) {
				count[a.charAt(i) - 'a']++;
			}
			
			for(int j=0;j<b.length();j++) {
				count[a.charAt(j) - 'a']--;
			}
			
			for(int i=0;i<count.length;i++) {
				if(count[i]!=0) {
					return false;
				}
			}
			
			return true;
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "anagram";
		String b = "nagaram";
		boolean ans = anagram(a,b);
		System.out.println(ans);
	}

}
