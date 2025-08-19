package august;

public class Check_if_a_Word_Occurs_As_a_prefix {

	public static int word(String a, String b) {
		
		String[] c = a.split("\\s+");
		
		for(int i=0;i<c.length;i++) {
			
			if(c[i].contains(b)) {
				return i+1;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "I love eating burger";
		String b = "zz";
		
		int ans = word(a,b);
		System.out.println(ans);
	}

}
