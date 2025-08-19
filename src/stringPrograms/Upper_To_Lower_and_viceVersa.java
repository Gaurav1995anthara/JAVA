package stringPrograms;

public class Upper_To_Lower_and_viceVersa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaURaV varMA Is RunnINg";
		char c[] = a.toCharArray();
		String ans = "";
		for(int i=0;i<c.length;i++) {
			
			if(Character.isUpperCase(c[i])) {
				
				ans = ans + Character.toLowerCase(c[i]);
				
			}else {
				ans = ans + Character.toUpperCase(c[i]);
			}
		}
		
		System.out.println(ans);
	}

}
