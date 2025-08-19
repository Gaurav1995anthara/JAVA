package arrays;

public class SubSequence {

	public static boolean sub(String a, String b) {
		
		int fi = 0;
		for(int i=0;i<a.length();i++) {
			
			if(!b.contains(String.valueOf(a.charAt(i)))) {
				return false;
			}else {
				
				int res = b.indexOf(a.charAt(i));
				if(fi > res) {
					return false;
				}
				fi = res;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "adh";
		String b = "ahbgdc";
		
		boolean ans = sub(a,b);
		System.out.println(ans);
	}

}
