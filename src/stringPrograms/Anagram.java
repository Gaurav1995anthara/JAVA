package stringPrograms;

public class Anagram {

	public static boolean anagram(String a,String b) {
		
		int count;
		int res = 0;
		if(a.length()!=b.length()) {
			
			return false;
		}
		
		char c[] = a.toCharArray();
		char d[] = b.toCharArray();
		System.out.println(c.length);
		
		for(int i=0;i<=c.length-1;i++) {
			count = 0;
			for(int j=0;j<=d.length-1;j++) {
				
				if(c[i] == d[j]) {
					
					count++;
					d[j] = 0;
					break;
				}
				
			}
			if(count == 1) {
				res++;
			}
			
		}
		
		if(res == c.length) {
			return true;
		}else {
			return false;
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcda";
		String b = "cabda";
		boolean results = anagram(a,b);
		if(results) {
			System.out.println("Anagram");
		}else {
			System.out.println("Not Anagram");
		}
		
	}

}
