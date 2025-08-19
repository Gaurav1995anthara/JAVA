package stringPrograms;

public class Trim {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "       gaurav    is a      good player    ";
		System.out.println(a.length());
		//gaurav is a good player
		String ans = "";
		
		char c[] = a.toCharArray();
		
		for(int i=0;i<c.length-1;i++) {
			
			if(c[i] == ' ' && c[i+1] == ' ') {
				continue;
			}else {
				ans = ans + c[i+1];
			}
		}
		System.out.println(ans.length());
		System.out.println("-"+ans+"-");
	}

}
